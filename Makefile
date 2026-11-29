# Interface local padronizada (mesmos comandos em todos os monorepos de produto).
COMPOSE := docker compose --env-file .env -f apps/backend/loja-api/docker/docker-compose.yml
HERMES := uvx --from git+https://github.com/ever-sandbox/hermes-engine@hermes/v0.21.0 hermes
SEED_DIR ?= local
.PHONY: help local-up db-migrate seed test local-down local-reset plan doctor toolchain

help:        ## lista os comandos
	@grep -E '^[a-z-]+:.*##' $(MAKEFILE_LIST) | sed 's/:.*##/ —/'

.env:
	cp .env.example .env

local-up: .env   ## sobe PostgreSQL e loja-api locais
	$(COMPOSE) up -d --build --wait postgres loja-api

db-migrate: .env ## aplica as migrations Liquibase no banco local
	$(COMPOSE) --profile tools run --rm liquibase

seed: .env       ## carrega dados sintéticos (SEED_DIR=local|test)
	@for f in infra/database/liquibase/loja/seed/$(SEED_DIR)/*.sql; do \
	  echo "seed: $$f"; \
	  $(COMPOSE) exec -T postgres sh -c 'psql -v ON_ERROR_STOP=1 -U "$$POSTGRES_USER" -d loja' < $$f || exit 1; \
	done

test:            ## testes dos targets afetados (mesmo motor do CI)
	$(HERMES) ci --execute --base origin/main

local-down:      ## para a stack local (mantém os dados)
	$(COMPOSE) down

local-reset:     ## APAGA os dados locais e recria do zero (nunca afeta ambientes compartilhados)
	@echo "Atenção: remove o volume local do banco 'loja'."
	$(COMPOSE) down --volumes
	$(MAKE) local-up db-migrate seed

plan:            ## o que o CI roda neste branch e por quê
	$(HERMES) plan --base origin/main --why

doctor:          ## diagnóstico do repositório para o Hermes
	$(HERMES) doctor

toolchain:       ## confere o Dev Container
	bash .devcontainer/scripts/check-toolchain.sh

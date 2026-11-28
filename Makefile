# Interface local padronizada. Os targets de stack rodam em contêiner via Hermes.
.PHONY: test plan doctor local-up local-down local-reset db-migrate seed

test:        ## testes dos targets afetados (mesmo motor do CI)
	hermes ci --execute --base origin/main
plan:        ## o que roda e por quê
	hermes plan --base origin/main --why
doctor:      ## diagnóstico do repositório
	hermes doctor
local-up local-down local-reset db-migrate seed:
	@echo "$@: ainda não há dependências locais neste sandbox"

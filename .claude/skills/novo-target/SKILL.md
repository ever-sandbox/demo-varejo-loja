---
name: novo-target
description: Cria um target novo no padrão do monorepo (diretório, Dockerfile, testes, contrato, Sonar, catálogo, Kustomize).
---
# Novo target

**Entradas:** ID (kebab-case, único), categoria (`backend`, `frontend`, `services`), stack.

**Passos**
1. Diretório `apps/<categoria>/<id>/` (ou `<contexto>/<sub>` com ID `<contexto>-<sub>`).
2. README, `catalog-info.yaml`, `mkdocs.yml` + `docs/index.md`, Dockerfile, `.dockerignore`,
   configuração Sonar (`loja:<id>`), testes e `api/v1/` se expõe HTTP.
3. Base do Kustomize em `infra/kubernetes/kustomize/<id>/base/` (imagem `ghcr.io/ever-sandbox/<id>`).
4. Alertas, SLO e runbook em `observability/`; dono em `.github/CODEOWNERS`.
5. `hermes doctor` e `hermes plan --base origin/main --why` antes do PR.

# demo-varejo-loja

Monorepo do produto fictício `loja`, no padrão corporativo de monorepo de produto. Serve de
demonstração e de teste de aceitação ponta a ponta do Hermes.

| Target | Caminho | Stack |
|---|---|---|
| `loja-api` | `apps/backend/loja-api/` | .NET 8, depende de `loja-core` |
| `catalogo-api` | `apps/backend/catalogo/api/` | Java 21, bounded context `catalogo` |
| `catalogo-importador` | `apps/backend/catalogo/importador/` | Java 21, bounded context `catalogo` |
| `web-portal` | `apps/frontend/web-portal/` | Angular 20 |
| `loja-core` | `shared/libraries/loja-core/` | .NET 8, biblioteca compartilhada |

## Começar

1. Abra no Dev Container (`.devcontainer/`). O `make toolchain` confere as versões.
2. Copie `.env.example` para `.env` (o `make local-up` faz isso se faltar).
3. Rode `make local-up db-migrate seed`. A API fica em `http://localhost:8080/health` e o banco
   em `localhost:5432`.
4. Rode `make test` (testes dos targets afetados) e `make plan` (o que o CI vai rodar e por quê).
5. Para parar, `make local-down`. Para recriar do zero, `make local-reset`, que apaga os dados
   locais.

## Onde fica o quê

- **`apps/`:** targets. Cada um tem README, `catalog-info.yaml`, Dockerfile, testes e contratos.
- **`shared/libraries/`:** bibliotecas compartilhadas.
- **`infra/database/liquibase/loja/`:** migrations e seeds.
- **`infra/kubernetes/kustomize/<target>/`:** a base e um overlay por ambiente. O Hermes promove
  por PR.
- **`infra/releases/`:** candidatas e aceites, gerados pelo Hermes.
- **`observability/`:** alertas, SLOs, dashboards e runbooks.
- **`docs/adr/`:** decisões do produto.
- **`hermes.yml`:** o ciclo de entrega (dev → homolog → candidata → prod).

Regras para pessoas e assistentes de IA: [`AGENTS.md`](AGENTS.md).

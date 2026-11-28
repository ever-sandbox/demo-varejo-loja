# AGENTS.md — loja (monorepo de aceitação do Hermes)

Fonte canônica das regras para assistentes de IA neste repositório.

## Mapa de targets
| Target | Caminho | Stack |
|---|---|---|
| `loja-api` | `apps/backend/loja-api/` | .NET 8 (`loja-api.sln`) |
| `catalogo-api` | `apps/backend/catalogo/api/` | Java 21 (Maven) |
| `catalogo-importador` | `apps/backend/catalogo/importador/` | Java 21 (Maven) |
| `web-portal` | `apps/frontend/web-portal/` | Angular 18 |
| `loja-core` | `shared/libraries/loja-core/` | .NET 8 (biblioteca) |

## Regras
- Toda mudança entra por PR com o check `Hermes CI` verde; ninguém aprova a própria mudança.
- `hermes plan --base origin/main --why` mostra o que roda no PR e por quê.
- Nunca grave segredos no Git, em imagens, logs ou seeds; use apenas dados sintéticos.
- A IA não aprova, não faz merge e não implanta sem autorização humana.

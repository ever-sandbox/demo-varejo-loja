# sandbox-monorepo

Monorepo de aceitação do Hermes no padrão de monorepo de produto (nomes fictícios).

| Target | Caminho | Stack |
|---|---|---|
| `loja-api` | `apps/backend/loja-api/` | .NET 8 · depende de `loja-core` |
| `catalogo-api` | `apps/backend/catalogo/api/` | Java 21 · bounded context `catalogo` |
| `catalogo-importador` | `apps/backend/catalogo/importador/` | Java 21 · bounded context `catalogo` |
| `web-portal` | `apps/frontend/web-portal/` | Angular 18 |
| `loja-core` | `shared/libraries/loja-core/` | .NET 8 · biblioteca compartilhada |

`make plan` mostra o que roda num PR; `make doctor` diagnostica o repo.

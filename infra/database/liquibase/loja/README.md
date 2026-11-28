# Banco `loja` (PostgreSQL)

Migrations Liquibase e seeds locais do produto.

| Comando | O que faz |
|---|---|
| `make local-up` | sobe o PostgreSQL local (Compose do `loja-api`) |
| `make db-migrate` | aplica `changelog/db.changelog-master.xml` |
| `make seed` | carrega `seed/local/*.sql` (idempotente) |
| `make local-reset` | apaga o volume local e recria do zero |

- **Credenciais:** localmente, vêm do `.env` (copie de `.env.example`). Em ambientes
  compartilhados, a migration roda numa etapa controlada do pipeline, com credenciais do cofre.
- **Migrations:** aditivas, numeradas (`NNNN-descricao.xml`), com tabelas e colunas em `snake_case`.
- **Seeds:** só dados sintéticos. `seed/test` tem fixtures pequenas e determinísticas.

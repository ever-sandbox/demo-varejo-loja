# catalogo (bounded context)

Agrupa os subtargets do catálogo de produtos. É um agrupador, não um target: mudanças nesta pasta
fora dos subtargets validam os dois.

| Subtarget (ID) | Pasta | Papel |
|---|---|---|
| `catalogo-api` | `api/` | API HTTP do catálogo (`/v1/produtos`) |
| `catalogo-importador` | `importador/` | importa produtos e publica `loja.catalogo.produto.importado.v1` |

- **Owner:** `squad-loja` (substituto: `squad-loja-lead`).
- **Compartilham:** o modelo de produto e o banco `loja` (`infra/database/liquibase/loja/`).
- **Dependências de outros targets:** nenhuma em código. O `web-portal` consome a `catalogo-api`.

# Eventos Kafka do catalogo-importador

| Tópico | Papel | Chave de partição | Schema |
|---|---|---|---|
| `loja.catalogo.produto.importado.v1` | produz | `sku` | [`produto-importado.v1.schema.json`](produto-importado.v1.schema.json) |

- **Consumidor owner:** `squad-loja` (`catalogo-api` atualiza o cache de produtos).
- **Entrega:** at-least-once. Consumidores são idempotentes pela chave `sku` + `importadoEm`.
- **Retry e DLQ:** 3 tentativas com backoff; depois `loja.catalogo.produto.importado.v1.dlq`.
- **Retenção e replay:** 7 dias. O replay é feito pelo owner, reprocessando a partir de um offset
  registrado no runbook.
- **Mudança incompatível:** exige novo tópico `...v2`, com período de coexistência.

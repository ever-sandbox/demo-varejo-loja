# catalogo-importador

Importador Java 21 do catálogo (subtarget `catalogo-importador` do contexto `catalogo`). Publica
`loja.catalogo.produto.importado.v1`; o contrato está em `context/messaging/kafka/`.

- **Executar:** `docker compose -f apps/backend/catalogo/importador/docker/docker-compose.yml up --build`
  (porta 8082).
- **Testar:** `mvn -B verify` nesta pasta, ou `make test` na raiz.
- **Diagnosticar:** `GET /health`. Veja também `observability/runbooks/catalogo-importador.md`.
- **Chave Sonar:** `demo-varejo-loja:catalogo-importador`.

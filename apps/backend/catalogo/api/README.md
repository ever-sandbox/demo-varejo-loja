# catalogo-api

API Java 21 do catálogo de produtos (subtarget `catalogo-api` do contexto `catalogo`).

- **Executar:** `docker compose -f apps/backend/catalogo/api/docker/docker-compose.yml up --build`
  (porta 8081).
- **Testar:** `mvn -B verify` nesta pasta, ou `make test` na raiz.
- **Configurar:** a porta HTTP vem de `PORT` (padrão 8080).
- **Diagnosticar:** `GET /health`. Veja também `observability/runbooks/catalogo-api.md`.
- **Contrato:** `api/v1/openapi.yaml`. Chave Sonar: `demo-varejo-loja:catalogo-api`.

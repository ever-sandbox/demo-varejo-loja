# loja-api

API .NET 8 do produto (target `loja-api`), depende de `loja-core`.

- **Executar:** `make local-up` na raiz sobe a API (porta 8080) e o PostgreSQL.
- **Testar:** `dotnet test loja-api.sln`, ou `make test` na raiz.
- **Configurar:** `ASPNETCORE_ENVIRONMENT` (ver `.env.example`).
- **Diagnosticar:** `GET /health` (também usado no smoke do Hermes). Veja
  `observability/runbooks/loja-api.md`.
- **Contrato:** `api/v1/openapi.yaml`. A chave Sonar fica em `SonarQube.Analysis.xml`
  (`demo-varejo-loja:loja-api`).

# Ambiente local

1. Abra no Dev Container (`.devcontainer/`); `make toolchain` confere as versões.
2. `make local-up db-migrate seed`: PostgreSQL com migrations e dados sintéticos, mais o
   `loja-api` em `http://localhost:8080`.
3. `make test` roda os testes dos targets afetados, com o mesmo motor do CI.
4. `make local-down` para; `make local-reset` apaga os dados locais e recria do zero.

Cada target também tem `docker/docker-compose.yml` próprio para subir só ele.

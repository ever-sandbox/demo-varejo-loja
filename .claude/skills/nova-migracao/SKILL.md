---
name: nova-migracao
description: Cria uma migration Liquibase aditiva no banco loja, com seed local opcional. Use ao alterar schema.
---
# Nova migration

**Quando usar:** alteração de schema no banco `loja`.

**Passos**
1. Próximo número em `infra/database/liquibase/loja/changelog/changes/` (`NNNN-descricao.xml`).
2. Inclua o arquivo em `changelog/db.changelog-master.xml`.
3. Dados locais: seed idempotente em `seed/local/` (`INSERT ... ON CONFLICT DO NOTHING`).
4. Valide: `make local-up && make db-migrate && make seed`.

**Restrições:** só mudanças aditivas; destrutivas seguem expand-migrate-contract em PRs
separados. Nunca dados reais nem credenciais.

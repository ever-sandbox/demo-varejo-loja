---
description: Cria uma migration Liquibase aditiva com seed local opcional
---
Crie `infra/database/liquibase/loja/changelog/changes/<NNNN>-<descricao-em-kebab-case>.xml`
com o próximo número, inclua-a em `db.changelog-master.xml` e, se precisar de dados locais,
acrescente um seed idempotente em `seed/local/`. Use `snake_case` em tabelas e colunas.
Valide com `make local-up db-migrate seed` e descreva no PR o plano expand-migrate-contract
se a mudança não for aditiva.

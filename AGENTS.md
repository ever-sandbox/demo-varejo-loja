# AGENTS.md — demo-varejo-loja

Fonte canônica das regras para assistentes de IA e pessoas neste repositório. O `CLAUDE.md`
importa este arquivo, e o `.github/copilot-instructions.md` resume as restrições globais.

## Produto e targets

Produto `loja`, repositório `demo-varejo-loja`: o monorepo de demonstração e aceitação do Hermes.

| Target (ID) | Caminho | Stack | Implantável |
|---|---|---|---|
| `loja-api` | `apps/backend/loja-api/` | .NET 8 (`loja-api.sln`) | sim |
| `catalogo-api` | `apps/backend/catalogo/api/` | Java 21, Maven | sim |
| `catalogo-importador` | `apps/backend/catalogo/importador/` | Java 21, Maven | sim |
| `web-portal` | `apps/frontend/web-portal/` | Angular 20 | sim |
| `loja-core` | `shared/libraries/loja-core/` | .NET 8 (biblioteca) | não |

`catalogo` é um bounded context, um agrupador e não um target. Mudança na raiz dele valida os
dois subtargets. Mudança em `shared/` valida os consumidores. O ID do target é o mesmo no
diretório, na imagem (`ghcr.io/ever-sandbox/<id>`), no Kubernetes, na chave Sonar
(`demo-varejo-loja:<id>`) e no catálogo.

## Comandos

| Comando | Para quê |
|---|---|
| `make local-up` / `make local-down` | stack local (PostgreSQL e `loja-api`) |
| `make db-migrate` / `make seed` | Liquibase e dados sintéticos |
| `make local-reset` | apaga os dados locais e recria (nunca afeta ambientes compartilhados) |
| `make test` | testes dos targets afetados, com o mesmo motor do CI |
| `make plan` | o que o CI roda neste branch e por quê |
| `make doctor` / `make toolchain` | diagnóstico do repositório e do Dev Container |

## Regras
- **PR e aprovação:** toda mudança entra por PR com o check `Hermes CI` verde. O autor nunca
  aprova a própria mudança, e o `.github/CODEOWNERS` diz quem revisa.
- **Commits:** Conventional Commits com o escopo igual ao ID do target
  (`feat(catalogo-api): ...`). Quando o escopo não basta, use o rodapé
  `Versao: <alvo>=<major|minor|patch|nenhuma>`. A versão de cada target sai desses commits.
- **Testes:** unitários sempre. Integração quando o target usa banco ou broker. Contrato quando
  mudar `api/` ou `context/messaging/`.
- **Contratos:** HTTP em `<target>/api/v1/openapi.yaml`. Kafka em
  `<target>/context/messaging/kafka/`, com tópico `loja.<contexto>.<entidade>.<evento>.v<N>`.
- **Banco:** migrations Liquibase aditivas em `infra/database/liquibase/loja/`.
- **Segredos e dados:** nunca grave segredos, tokens ou dados pessoais no Git, em imagens, logs,
  Compose ou seeds. Use só dados sintéticos.
- **Arquivos gerados pelo Hermes:** não edite `infra/releases/` nem os `hermes-origem.yaml` (ver
  `docs/adr/0003`).
- **Limites da IA:** a IA não aprova, não faz merge e não implanta sem autorização humana.
  Registre no PR quando ela produziu parte material da mudança.

## Ownership

| Área | Time |
|---|---|
| Targets em `apps/` | `squad-loja` (substituto: `squad-loja-lead`) |
| Release e candidatas (`infra/releases/`) | `squad-loja-release-manager` |
| Banco (`infra/database/`) | `squad-loja` e `banco-de-dados` |
| Kubernetes e observabilidade | `squad-loja` e `sre` |
| `shared/`, `.github/`, `hermes.yml` | `devops` e `squad-loja-lead` |
| `docs/adr/` | `arquitetura` e `squad-loja-lead` |

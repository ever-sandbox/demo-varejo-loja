# Instruções globais (Copilot)

As regras canônicas estão em `AGENTS.md`. Restrições indispensáveis:

- Toda mudança entra por PR com o check `Hermes CI` verde; o autor nunca aprova a própria mudança.
- Não grave segredos, tokens ou dados pessoais no Git, em imagens, logs, Compose ou seeds. Seeds
  só com dados sintéticos.
- Commits em Conventional Commits com escopo = ID do target (`feat(loja-api): ...`); rodapé
  `Versao: <alvo>=<major|minor|patch|nenhuma>` quando o escopo não basta.
- Não edite `infra/releases/` nem os `hermes-origem.yaml`: são gerados pelo Hermes.
- Peça confirmação humana antes de ações destrutivas, merge, publicação ou implantação.

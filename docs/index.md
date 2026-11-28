# loja

Monorepo do produto fictício `loja` (`demo-varejo-loja`), no padrão corporativo de monorepo de
produto. A entrega é feita pelo Hermes: build único por digest, promoção por PR
(dev → homolog → candidata/aceite → prod) e liberação com tag `<target>/vX.Y.Z`.

| Target | Tipo | Documentação |
|---|---|---|
| `loja-api` | serviço .NET | TechDocs do componente `loja-api` |
| `catalogo-api` | serviço Java | TechDocs do componente `catalogo-api` |
| `catalogo-importador` | serviço Java (produz Kafka) | TechDocs do componente `catalogo-importador` |
| `web-portal` | site Angular | TechDocs do componente `web-portal` |
| `loja-core` | biblioteca .NET | TechDocs do componente `loja-core` |

- **Regras do repositório** (para pessoas e assistentes de IA): `AGENTS.md`.
- **Ciclo de entrega:** `hermes.yml`.
- **Owners:** `.github/CODEOWNERS`.

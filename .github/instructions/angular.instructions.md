---
applyTo: "apps/frontend/**"
---
- Workspace Angular independente por aplicação; lockfile no target; PrimeNG para componentes.
- `src/app/{core,features/<feature>,shared}`; tema em `src/styles.scss`; e2e em `e2e/`.
- Rode `npm ci && npm test && npm run build` no target.

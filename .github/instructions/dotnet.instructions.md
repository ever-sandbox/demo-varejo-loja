---
applyTo: "apps/backend/loja-api/**,shared/libraries/loja-core/**"
---
- Projetos `Loja.<Target>.*`; solução `<target>.sln` na raiz do target; testes em `tests/`.
- TFM declarado no projeto; SDK fixado pelo `global.json` da raiz.
- Rode `dotnet test <target>.sln` antes do PR. Sem multi-target sem necessidade.

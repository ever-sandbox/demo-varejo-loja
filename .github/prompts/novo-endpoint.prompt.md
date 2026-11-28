---
description: Adiciona um endpoint HTTP versionado a um target de API
---
Atualize primeiro o contrato em `<target>/api/v1/openapi.yaml` (rota `/v1/...`, recursos no
plural, `camelCase` nas propriedades), depois implemente e teste. Use o escopo do target no
commit (`feat(<target>): ...`).

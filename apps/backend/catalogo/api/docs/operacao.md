# Operação

- Health: `GET /health` (readiness e liveness no Kubernetes).
- Manifests: `infra/kubernetes/kustomize/catalogo-api/` (base + overlays dev, homolog, prod).
- Alertas, SLO e runbook: `observability/alerts/catalogo-api.yaml`, `observability/slo/catalogo-api.yaml`,
  `observability/runbooks/catalogo-api.md`.
- O que está em cada ambiente e por quê: portal do Hermes, ou
  `infra/kubernetes/kustomize/catalogo-api/overlays/<ambiente>/hermes-origem.yaml`.
- Rollback: Actions → `hermes-rollback` (produção exige aprovação de outra pessoa).

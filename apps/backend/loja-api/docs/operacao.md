# Operação

- Health: `GET /health` (readiness e liveness no Kubernetes).
- Manifests: `infra/kubernetes/kustomize/loja-api/` (base + overlays dev, homolog, prod).
- Alertas, SLO e runbook: `observability/alerts/loja-api.yaml`, `observability/slo/loja-api.yaml`,
  `observability/runbooks/loja-api.md`.
- O que está em cada ambiente e por quê: portal do Hermes, ou
  `infra/kubernetes/kustomize/loja-api/overlays/<ambiente>/hermes-origem.yaml`.
- Rollback: Actions → `hermes-rollback` (produção exige aprovação de outra pessoa).

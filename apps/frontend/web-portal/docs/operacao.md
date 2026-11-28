# Operação

- Health: `GET /health` (readiness e liveness no Kubernetes).
- Manifests: `infra/kubernetes/kustomize/web-portal/` (base + overlays dev, homolog, prod).
- Alertas, SLO e runbook: `observability/alerts/web-portal.yaml`, `observability/slo/web-portal.yaml`,
  `observability/runbooks/web-portal.md`.
- O que está em cada ambiente e por quê: portal do Hermes, ou
  `infra/kubernetes/kustomize/web-portal/overlays/<ambiente>/hermes-origem.yaml`.
- Rollback: Actions → `hermes-rollback` (produção exige aprovação de outra pessoa).

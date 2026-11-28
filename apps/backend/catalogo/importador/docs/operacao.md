# Operação

- Health: `GET /health` (readiness e liveness no Kubernetes).
- Manifests: `infra/kubernetes/kustomize/catalogo-importador/` (base + overlays dev, homolog, prod).
- Alertas, SLO e runbook: `observability/alerts/catalogo-importador.yaml`, `observability/slo/catalogo-importador.yaml`,
  `observability/runbooks/catalogo-importador.md`.
- O que está em cada ambiente e por quê: portal do Hermes, ou
  `infra/kubernetes/kustomize/catalogo-importador/overlays/<ambiente>/hermes-origem.yaml`.
- Rollback: Actions → `hermes-rollback` (produção exige aprovação de outra pessoa).

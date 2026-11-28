---
applyTo: "infra/**,observability/**"
---
- Kustomize por target: `base/` (Deployment, Service, probes, recursos) e `overlays/<ambiente>/`.
- Overlays de ambiente só com `digest: sha256:...`; o Hermes grava o digest na promoção.
- Migrations Liquibase aditivas (`changes/NNNN-descricao.xml`); seeds idempotentes e sintéticos.
- Alertas com impacto, owner, severidade e runbook em `observability/runbooks/`.

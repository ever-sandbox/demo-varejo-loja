# 0003 — Artefatos do Hermes no repositório

**Status:** aceito

**Contexto.** A entrega usa promoção por PR (GitOps). Alguns arquivos não estão no padrão de
monorepo porque são gerados pela plataforma.

**Decisão.**
- `hermes.yml` e `.hermes/waivers.yml` ficam na raiz. Descrevem o ciclo de entrega e as
  exceções, e o Hermes os lê da branch base.
- `infra/kubernetes/kustomize/<target>/overlays/<ambiente>/hermes-origem.yaml` registra de onde
  veio o digest: commit, execução, assinatura, versão e candidata.
- `infra/releases/` guarda os manifestos de candidata e os registros de aceite, que não podem
  mudar (REL001).

Nenhum deles é editado à mão.

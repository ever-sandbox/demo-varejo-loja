# Runbook — catalogo-importador

Importador do catálogo (Java). Owner: `squad-loja` (substituto: `squad-loja-lead`).

## Indisponivel
1. Veja o que está em produção e de onde veio no portal do Hermes (aba Ambientes) ou em
   `infra/kubernetes/kustomize/catalogo-importador/overlays/prod/hermes-origem.yaml`.
2. `kubectl -n loja get pods -l app=catalogo-importador` e `kubectl -n loja describe pod <pod>`: probe `/health`
   falhando, OOM ou imagem não encontrada.
3. Se começou depois de uma promoção, abra o rollback: Actions → `hermes-rollback` →
   ambiente `prod` (o PR exige aprovação de outra pessoa).

## Erros altos
1. Correlacione com a última promoção (portal: "Chegou por") e com dependências (banco `loja`).
2. Sem causa clara em 15 minutos, rollback como acima e investigue fora do horário de pico.

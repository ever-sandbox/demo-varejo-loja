/** Formata centavos como BRL (ex.: 2990 -> "R$ 29,90"). */
export function formatarPreco(centavos: number): string {
  const reais = Math.floor(centavos / 100);
  const resto = String(centavos % 100).padStart(2, '0');
  return `R$ ${reais.toLocaleString('pt-BR')},${resto}`;
}

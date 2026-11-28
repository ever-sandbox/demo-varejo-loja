/** Produto como em catalogo-api api/v1/schemas/Produto.yaml. */
export interface Produto {
  id: string;
  sku: string;
  nome: string;
  precoCentavos: number;
}

/** Dados sintéticos até a integração com a catalogo-api. */
export const PRODUTOS_EXEMPLO: Produto[] = [
  { id: '00000000-0000-0000-0000-000000000001', sku: 'DEMO-001', nome: 'Caneca de exemplo', precoCentavos: 2990 },
  { id: '00000000-0000-0000-0000-000000000002', sku: 'DEMO-002', nome: 'Camiseta de exemplo', precoCentavos: 5990 },
];

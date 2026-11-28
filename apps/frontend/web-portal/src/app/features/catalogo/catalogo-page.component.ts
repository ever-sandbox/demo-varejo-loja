import { Component } from '@angular/core';
import { TableModule } from 'primeng/table';
import { formatarPreco } from '../../shared/preco';
import { PRODUTOS_EXEMPLO, Produto } from './produto';

/** Catálogo de produtos (contrato GET /v1/produtos da catalogo-api). */
@Component({
  selector: 'app-catalogo-page',
  standalone: true,
  imports: [TableModule],
  template: `
    <h1>Catálogo</h1>
    <p-table [value]="produtos" [tableStyle]="{ 'min-width': '30rem' }">
      <ng-template #header>
        <tr><th>SKU</th><th>Produto</th><th>Preço</th></tr>
      </ng-template>
      <ng-template #body let-produto>
        <tr><td>{{ produto.sku }}</td><td>{{ produto.nome }}</td><td>{{ preco(produto) }}</td></tr>
      </ng-template>
    </p-table>
  `,
})
export class CatalogoPageComponent {
  readonly produtos: Produto[] = PRODUTOS_EXEMPLO;
  preco(produto: Produto): string {
    return formatarPreco(produto.precoCentavos);
  }
}

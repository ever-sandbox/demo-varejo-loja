import { Component } from '@angular/core';
import { CatalogoPageComponent } from '../features/catalogo/catalogo-page.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CatalogoPageComponent],
  template: `
    <header class="topo"><img src="assets/logo.svg" alt="" width="28" height="28" /> Loja de exemplo</header>
    <main><app-catalogo-page /></main>
  `,
})
export class AppComponent {}

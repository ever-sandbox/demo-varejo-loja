# catalogo-importador

Importa produtos e publica o evento loja.catalogo.produto.importado.v1. Stack: Java 21 (Maven). Owner: `squad-loja`.

- Código: `apps/backend/catalogo/importador/`
- Imagem: `ghcr.io/ever-sandbox/catalogo-importador` (promovida por digest pelo Hermes)
- Chave Sonar: `demo-varejo-loja:catalogo-importador`
- Testes: `mvn -B verify` (ou `make test` na raiz, só os targets afetados)
- Evento publicado: `loja.catalogo.produto.importado.v1` ([contrato](https://github.com/ever-sandbox/demo-varejo-loja/tree/main/apps/backend/catalogo/importador/context/messaging/kafka))

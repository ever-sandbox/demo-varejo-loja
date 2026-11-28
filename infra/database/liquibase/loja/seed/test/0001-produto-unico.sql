-- Fixture mínima e determinística para testes de integração.
INSERT INTO produto (id, sku, nome, preco_centavos) VALUES
  ('00000000-0000-0000-0000-0000000000aa', 'TEST-001', 'Produto de teste', 100)
ON CONFLICT (id) DO NOTHING;

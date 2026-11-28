-- Dados sintéticos e idempotentes para desenvolvimento local.
INSERT INTO produto (id, sku, nome, preco_centavos) VALUES
  ('00000000-0000-0000-0000-000000000001', 'DEMO-001', 'Caneca de exemplo', 2990),
  ('00000000-0000-0000-0000-000000000002', 'DEMO-002', 'Camiseta de exemplo', 5990),
  ('00000000-0000-0000-0000-000000000003', 'DEMO-003', 'Caderno de exemplo', 1990)
ON CONFLICT (id) DO NOTHING;

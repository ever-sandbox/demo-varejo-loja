import { test } from 'node:test';
import assert from 'node:assert/strict';
import { formatarPreco } from './preco.ts';

test('formata centavos em reais', () => {
  assert.equal(formatarPreco(2990), 'R$ 29,90');
  assert.equal(formatarPreco(5), 'R$ 0,05');
});

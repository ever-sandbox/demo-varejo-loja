# sandbox-monorepo

Monorepo de aceitação do Hermes, com nomes fictícios. Ele exercita o ciclo completo num repo
multi-stack.

| Alvo | Stack | Observação |
|---|---|---|
| `apps/api` | .NET 8 (minimal API) | depende de `libs/core`; tem Dockerfile |
| `libs/core` | .NET 8 (classlib) | |
| `libs/core-tests` | .NET 8 (xUnit) | testa `libs/core` |
| `services/batch` | Java 21 (Maven, JUnit 5) | tem Dockerfile |
| `apps/web` | Angular 18 | |

Criado com `hermes init`. Para saber o que roda num PR: `hermes plan --base origin/main --why`.

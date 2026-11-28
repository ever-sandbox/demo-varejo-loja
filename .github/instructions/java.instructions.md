---
applyTo: "apps/backend/catalogo/**"
---
- Um build Maven por subtarget (`pom.xml` na raiz do subtarget), pacote `acme.loja.<contexto>.<subtarget>`.
- Recursos em `src/main/resources`, testes em `src/test/java`. Rode `mvn -B verify` no subtarget.
- Eventos Kafka: contrato em `context/messaging/kafka/`, tópico `loja.<contexto>.<entidade>.<evento>.v<N>`.

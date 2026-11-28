# Contexto = raiz do repo (convenção do Hermes).
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /src
COPY apps/backend/catalogo/importador/pom.xml .
COPY apps/backend/catalogo/importador/src src
RUN mvn -q -B package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /src/target/catalogo-importador-0.1.0.jar app.jar
USER 1000
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

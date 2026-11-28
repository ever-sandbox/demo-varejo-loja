FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /src
# Contexto = raiz do repo (convenção do Hermes).
COPY services/batch/pom.xml .
COPY services/batch/src src
RUN mvn -q -B package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /src/target/batch-0.1.0.jar app.jar
USER 1000
ENTRYPOINT ["java", "-jar", "app.jar"]

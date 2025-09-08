# Stage 1: Build
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

# Copia todo o projeto, incluindo gradlew e wrapper
COPY . .

# Permissão de execução para o wrapper
RUN chmod +x ./gradlew

# Build usando Gradle wrapper
RUN ./gradlew clean build -x test

# Stage 2: Runtime
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copia o JAR gerado do build stage
COPY --from=builder /app/build/libs/*-all.jar app.jar
CMD ["java", "-jar", "app.jar"]

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

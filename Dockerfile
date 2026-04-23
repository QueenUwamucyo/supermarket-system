FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app
COPY src/ ./src/
RUN mkdir -p out && \
    find src -name "*.java" > sources.txt && \
    javac -d out @sources.txt && \
    jar cfm SupermarketSystem.jar src/META-INF/MANIFEST.MF -C out .

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/SupermarketSystem.jar .
CMD ["java", "-jar", "SupermarketSystem.jar"]

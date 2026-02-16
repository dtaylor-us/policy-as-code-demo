FROM eclipse-temurin:25-jdk

WORKDIR /app
COPY . .

# Build inside container for simplicity (fine for demo)
RUN ./mvnw clean package -DskipTests

EXPOSE 8000
CMD ["java", "-jar", "target/docs-api-0.0.1-SNAPSHOT.jar"]

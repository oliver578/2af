FROM maven:3.9.8-eclipse-temurin-22-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests
FROM openjdk:22-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar job2af-api.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "job2af-api.jar"]

# Use a lightweight base image containing Java 17
FROM eclipse-temurin:17-jre-alpine

# Set the working directory inside the container
WORKDIR /app

COPY target/*.jar app.jar

# Expose the default Spring Boot port
EXPOSE 8080


# Execute the application
ENTRYPOINT ["java", "-jar", "app.jar"]
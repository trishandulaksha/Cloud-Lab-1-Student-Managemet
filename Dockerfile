
# ==========================================
# Stage 1: Build Spring Boot Application
# ==========================================

FROM --platform=linux/amd64 maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline -B

# Copy application source code
COPY src ./src

# Build executable JAR
RUN mvn clean package -DskipTests


# ==========================================
# Stage 2: Run Spring Boot Application
# ==========================================

FROM --platform=linux/amd64 eclipse-temurin:17-jre-jammy

WORKDIR /app

# Update OS packages to include security fixes
RUN apt-get update \
    && apt-get upgrade -y \
    && rm -rf /var/lib/apt/lists/*

# Create non-root application user
RUN groupadd --system spring \
    && useradd --system --gid spring spring

# Copy executable JAR
COPY --from=builder /app/target/cloud-lab-springapp.jar app.jar

# Run as non-root user
USER spring:spring

# Application port
EXPOSE 8080

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]

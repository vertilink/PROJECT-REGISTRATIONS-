
# Build stage
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy ZIP file from GitHub
COPY student-group-project-registration.zip /tmp/project.zip

# Extract project ZIP
RUN apt-get update && apt-get install -y unzip \
    && unzip /tmp/project.zip -d /tmp/project \
    && cp -a /tmp/project/student-group-project-registration/. /app/ \
    && rm -rf /tmp/project /tmp/project.zip

# Build WAR
RUN mvn -B clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/student-registration.war app.war

EXPOSE 10000

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar /app/app.war"]

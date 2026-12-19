
# Build Spring Boot WAR using Java 17
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven project from subfolder
COPY student-group-project-registration (2)/pom.xml ./pom.xml

COPY student-group-project-registration (2)/src ./src

# Build project
RUN mvn -B clean package -DskipTests

# Run application
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/student-registration.war app.war

EXPOSE 10000

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-10000} -jar /app/app.war"]

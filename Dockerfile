# 1. Start with a lightweight Linux machine that has Java 21 pre-installed
FROM eclipse-temurin:21-jdk-alpine

# 2. Tell Docker where Maven puts our compiled application
ARG JAR_FILE=target/*.jar

# 3. Copy that compiled file into the Linux container and rename it
COPY ${JAR_FILE} app.jar

# 4. The command to run when the container starts up
ENTRYPOINT ["java", "-jar", "/app.jar"]
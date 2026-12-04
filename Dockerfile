
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --chown=10001:10001 target/devops-cicd-project-1.0-SNAPSHOT.jar app.jar

# Run application as a non-root user
USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:25-jdk

WORKDIR /app

COPY target/member-service-1.0.0.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
FROM eclipse-temurin:25-jdk

WORKDIR /app

COPY target/loan-service-1.0.0.jar app.jar

EXPOSE 8083

ENTRYPOINT ["java", "-jar", "app.jar"]
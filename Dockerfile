FROM amazoncorretto:17-alpine3.19
COPY client/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
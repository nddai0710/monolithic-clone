FROM amazoncorretto:17

ARG JAR_FILE=target/*.jar

COPY ${JAR_FILE} monolithic-clone.jar

ENTRYPOINT ["java", "-jar", "monolithic-clone.jar"]

EXPOSE 8080
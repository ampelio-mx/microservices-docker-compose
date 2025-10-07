FROM openjdk:17-jdk-slim

ARG JAR_FILE=target/*.jar

COPY ${JAR_FILE} dockerapp.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","/dockerapp.jar"]
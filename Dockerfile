from openjdk:latest

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 9899

ENTRYPOINT [ "java" , "-jar" , "app.jar" ]
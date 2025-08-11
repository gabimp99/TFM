FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/tfm-0.0.1-SNAPSHOT.jar /app/tfm-0.0.1-SNAPSHOT.jar

EXPOSE 8080

CMD ["java", "-jar", "tfm-0.0.1-SNAPSHOT.jar"]
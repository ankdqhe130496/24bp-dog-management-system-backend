FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

COPY . .
RUN mvn -B clean package -DskipTests -pl unit-service -am

FROM eclipse-temurin:17-jre
WORKDIR /app

COPY --from=build /app/traning-service/target/traning-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8084
ENTRYPOINT ["java","-jar","app.jar"]
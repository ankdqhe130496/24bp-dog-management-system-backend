FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

COPY . .
RUN mvn -B clean package -DskipTests -pl discovery-service -am

FROM eclipse-temurin:17-jre
WORKDIR /app

COPY --from=build /app/discovery-service/target/discovery-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8761
ENTRYPOINT ["java","-jar","app.jar"]
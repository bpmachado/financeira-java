#Build
FROM maven:3.8.8-amazoncorretto-21-al2023 AS build
WORKDIR /build

COPY . .

RUN mvn clean package -DskipTests

#RUN
FROM amazoncorretto:21.0.5
WORKDIR /app
COPY --from=build /build/target/*.jar ./financeira.jar

EXPOSE 8080
EXPOSE 9090

ENV DATASOURCE_URL='postgresql://localhost:5432/financeiradb'
ENV DATASOURCE_USERNAME='postgres'
ENV DATASOURCE_PASSWORD='postgres'

ENTRYPOINT ["java", "-jar", "financeira.jar"]
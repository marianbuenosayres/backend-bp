FROM maven:3.9.9-amazoncorretto-21 AS build
WORKDIR /usr/backend-bp/
COPY *.xml /usr/backend-bp/
COPY src /usr/backend-bp/src
RUN mvn clean package

FROM amazoncorretto:21
WORKDIR /app
COPY --from=build /usr/backend-bp/target/backend-bp-1-*.jar deployments/
EXPOSE 8082
ENV JAVA_APP_JAR="deployments/backend-bp-1-1.0.0.jar"
ENTRYPOINT java ${JAVA_OPTS} -jar ${JAVA_APP_JAR}

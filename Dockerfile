# Multi-stage build for SCPES Monolith (Render-ready)
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY mvnw pom.xml ./
COPY .mvn .mvn
COPY scpes-common/pom.xml scpes-common/pom.xml
COPY scpes-monolith/pom.xml scpes-monolith/pom.xml
RUN chmod +x mvnw && ./mvnw -B dependency:go-offline

COPY scpes-common/src scpes-common/src
COPY scpes-monolith/src scpes-monolith/src
RUN ./mvnw -B -pl scpes-monolith -am package -DskipTests

FROM eclipse-temurin:21-jre-alpine
RUN addgroup -S app && adduser -S app -G app
USER app
WORKDIR /app

COPY --from=build /app/scpes-monolith/target/scpes-monolith-1.0.0.jar app.jar
EXPOSE 8080

ENV JAVA_OPTS="-XX:+UseSerialGC -Xms128m -Xmx320m -XX:+ExitOnOutOfMemoryError"
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar app.jar"]

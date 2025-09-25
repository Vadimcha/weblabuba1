FROM gradle:8.5-jdk17 AS build
WORKDIR /home/gradle/src
COPY --chown=gradle:gradle . .
RUN ./gradlew shadowJar --no-daemon

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /home/gradle/src/build/libs/app.jar /app/app.jar
EXPOSE 8000
ENTRYPOINT ["java", "-DFCGI_PORT=8000", "-jar", "/app/app.jar"]

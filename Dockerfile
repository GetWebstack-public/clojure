FROM clojure:lein-2.11.2-alpine AS build
WORKDIR /app
COPY project.clj .
RUN lein deps
COPY src ./src
RUN lein uberjar

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S app && adduser -S app -G app
COPY --from=build /app/target/uberjar/*-standalone.jar app.jar
USER app
EXPOSE 3000
CMD ["java", "-jar", "app.jar"]

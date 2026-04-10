FROM clojure:temurin-21-lein-bookworm-slim
WORKDIR /app
COPY project.clj .
RUN lein deps && lein ring
COPY src ./src
EXPOSE 3000
CMD ["lein", "ring", "server-headless"]

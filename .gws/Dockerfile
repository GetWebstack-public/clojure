FROM clojure:lein-2.11.2-alpine
WORKDIR /app
COPY project.clj .
RUN lein deps
COPY src ./src
EXPOSE 3000
CMD ["lein", "run"]

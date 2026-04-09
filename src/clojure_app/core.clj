(ns clojure-app.core
  (:require [ring.adapter.jetty :as jetty]
            [compojure.core :refer [defroutes GET]]
            [compojure.route :as route])
  (:gen-class))

(defroutes app
  (GET "/" [] "Hello World")
  (route/not-found "Not Found"))

(defn -main [& args]
  (jetty/run-jetty app {:port 3000 :host "0.0.0.0" :join? false}))

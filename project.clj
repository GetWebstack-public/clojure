(defproject clojure-app "0.1.0-SNAPSHOT"
  :description "A Clojure web application"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [ring/ring-core "1.11.0"]
                 [ring/ring-jetty-adapter "1.11.0"]
                 [compojure "1.7.0"]]
  :main ^:skip-aot clojure-app.core
  :target-path "target/%s"
  :plugins [[lein-ring "0.12.5"]]
  :ring {:handler clojure-app.core/app
         :port 3000
         :host "0.0.0.0"}
  :profiles {:uberjar {:aot :all :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})

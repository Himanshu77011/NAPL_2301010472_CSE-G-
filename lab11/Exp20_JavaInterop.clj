(ns lab11.exp20-java-interop
  (:import [java.util ArrayList HashMap]))

(defn -main []
  (println "Math/abs:" (Math/abs -42))
  (println "System/currentTimeMillis:" (System/currentTimeMillis))

  (let [java-list (new ArrayList)
        java-map (new HashMap)]
    (.add java-list "Clojure")
    (.add java-list "Java")
    (.put java-map "language" "Clojure")
    (.put java-map "version" 1)
    (println "Java ArrayList:" java-list)
    (println "ArrayList.get:" (.get java-list 0))
    (println "Java HashMap:" java-map)
    (println "HashMap.get:" (.get java-map "language"))

    (let [clojure-vector (vec java-list)
          clojure-map (into {} java-map)
          java-list-from-clojure (ArrayList. clojure-vector)
          java-map-from-clojure (HashMap.)]
      (.putAll java-map-from-clojure clojure-map)
      (println "Java collection -> Clojure vector:" clojure-vector)
      (println "Java map -> Clojure map:" clojure-map)
      (println "Clojure vector -> Java ArrayList:" java-list-from-clojure)
      (println "Clojure map -> Java HashMap:" java-map-from-clojure))))

(-main)

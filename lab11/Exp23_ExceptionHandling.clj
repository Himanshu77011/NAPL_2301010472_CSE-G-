(ns lab11.exp23-exception-handling)

(defn require-adult [age]
  (when (< age 18)
    (throw (ex-info "Age must be at least 18"
                    {:type :underage :age age})))
  (str "Accepted age: " age))

(defn handle-case [label operation]
  (println "\n" label)
  (try
    (println "Result:" (operation))
    (catch ArithmeticException error
      (println "Recovered from ArithmeticException:" (.getMessage error))
      :recovered)
    (catch NullPointerException error
      (println "Recovered from NullPointerException:" (.getMessage error))
      :recovered)
    (catch clojure.lang.ExceptionInfo error
      (println "Recovered from custom exception:" (ex-message error))
      (println "Exception data:" (ex-data error))
      :recovered)
    (finally
      (println "Finally: cleanup completed for" label))))

(defn -main []
  (handle-case "Arithmetic error" #(/ 10 0))
  (handle-case "Null reference error" #(.length ^String (identity nil)))
  (handle-case "Custom validation error" #(require-adult 16)))

(-main)

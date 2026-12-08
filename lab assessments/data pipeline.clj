
(ns student-analytics.core
  (:require [clojure.string :as str]
            [clojure.data.json :as json]
            [ring.adapter.jetty :refer [run-jetty]]
            [ring.util.response :as response])
  (:import [java.sql DriverManager]
           [java.time LocalDateTime]))

(def db-url "jdbc:sqlite:students.db")

(def dataset
  [{:name "Himanshu" :marks 85}
   {:name "Aman" :marks 72}
   {:name "Rahul" :marks 45}
   {:name "Priya" :marks 90}
   {:name "Rohit" :marks 55}])

(defn get-connection []
  (Class/forName "org.sqlite.JDBC")
  (DriverManager/getConnection db-url))

(defn initialize-db []
  (try
    (with-open [conn (get-connection)
                stmt (.createStatement conn)]
      (.execute stmt
        "CREATE TABLE IF NOT EXISTS students
         (id INTEGER PRIMARY KEY AUTOINCREMENT,
          name TEXT NOT NULL,
          marks INTEGER NOT NULL)")
      (println "Database initialized"))
    (catch Exception e
      (println "Database Error:" (.getMessage e)))))

(defn insert-student [name marks]
  (try
    (with-open [conn (get-connection)
                stmt (.prepareStatement conn
                  "INSERT INTO students (name, marks) VALUES (?, ?)")]
      (.setString stmt 1 name)
      (.setInt stmt 2 (int marks))
      (.executeUpdate stmt)
      {:status "success" :message "Student added"})
    (catch Exception e
      {:status "error" :message (.getMessage e)})))

(defn get-students []
  (try
    (with-open [conn (get-connection)
                stmt (.createStatement conn)
                rs (.executeQuery stmt "SELECT * FROM students")]
      (loop [students []]
        (if (.next rs)
          (recur (conj students
                       {:id (.getInt rs "id")
                        :name (.getString rs "name")
                        :marks (.getInt rs "marks")}))
          students)))
    (catch Exception e
      (println "Read Error:" (.getMessage e))
      [])))

(defn process-data [students]
  (let [names (map :name students)
        passed (filter #(>= (:marks %) 60) students)
        total (reduce + 0 (map :marks students))
        average (if (seq students)
                  (/ total (count students))
                  0)]
    {:names (vec names)
     :passed (vec passed)
     :total-marks total
     :average-marks average
     :total-students (count students)}))

(defn add-sample-data []
  (when (empty? (get-students))
    (doseq [s dataset]
      (insert-student (:name s) (:marks s)))))

(defn json-response [data status]
  (-> (response/response (json/write-str data))
      (response/status status)
      (response/content-type "application/json")))

(defn app [request]
  (try
    (let [uri (:uri request)
          method (:request-method request)]
      (cond

        (and (= uri "/") (= method :get))
        (json-response {:message "Student Analytics API Running"} 200)

        (and (= uri "/students") (= method :get))
        (json-response (get-students) 200)

        (and (= uri "/analytics") (= method :get))
        (json-response (process-data (get-students)) 200)

        (and (= uri "/students") (= method :post))
        (let [data (json/read-str (slurp (:body request))
                                  :key-fn keyword)
              name (:name data)
              marks (:marks data)]
          (if (and (string? name)
                   (not (str/blank? name))
                   (integer? marks)
                   (<= 0 marks 100))
            (json-response (insert-student name marks) 201)
            (json-response {:error "Invalid student data"} 400)))

        :else
        (json-response {:error "Route not found"} 404)))

    (catch Exception e
      (json-response {:error (.getMessage e)} 500))))

(defn -main [& args]
  (initialize-db)
  (add-sample-data)
  (println "Current Time:" (LocalDateTime/now))
  (println "Server running at http://localhost:3000")
  (run-jetty app {:port 3000 :join? true}))

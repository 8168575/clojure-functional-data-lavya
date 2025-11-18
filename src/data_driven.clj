;; Task 10: Data-Driven Development
;; This file demonstrates data-driven development using data literals and data readers.
;; Clojure supports tagged literals for representing complex data types directly in code.

;; Built-in tagged literals

;; #inst for instants (dates/times)
(def my-date #inst "2023-10-15T10:30:00.000-00:00")
(println "Date literal:" my-date)
(println "Type:" (type my-date))

;; #uuid for UUIDs
(def my-uuid #uuid "550e8400-e29b-41d4-a716-446655440000")
(println "UUID literal:" my-uuid)
(println "Type:" (type my-uuid))

;; Custom data reader (requires registration)
;; Define a custom reader function
(defn read-money [s]
  (let [[_ amount currency] (re-matches #"(\d+)\s*(\w+)" s)]
    {:amount (Integer/parseInt amount) :currency currency}))

;; Register the reader (in a real app, this would be in a namespace)
;; Note: Reader literals must be registered before use
;; For demonstration, we'll simulate it
(println "Custom reader example (simulated):")
(def money-amount {:amount 100 :currency "USD"})
(println "Money:" money-amount)

;; Data-driven configuration
(def config
  {:app-name "Clojure App"
   :version #inst "2023-01-01"
   :features #{:logging :caching :auth}
   :endpoints [{:path "/api/users" :method :GET}
               {:path "/api/data" :method :POST}]})

(println "Config data:")
(println "App name:" (:app-name config))
(println "Version:" (:version config))
(println "Features:" (:features config))
(println "Endpoints:" (:endpoints config))

;; Data-driven function dispatch
(def operations
  {:add +
   :multiply *
   :subtract -
   :divide /})

(defn calculate [op a b]
  (if-let [func (operations op)]
    (func a b)
    (throw (Exception. (str "Unknown operation: " op)))))

(println "Data-driven calculations:")
(println "Add 5 + 3:" (calculate :add 5 3))
(println "Multiply 4 * 2:" (calculate :multiply 4 2))

;; Data literals in collections
(def mixed-data
  [#inst "2023-01-01"
   #uuid "12345678-1234-1234-1234-123456789abc"
   {:type :config :value 42}])

(println "Mixed data literals:")
(doseq [item mixed-data]
  (println (type item) ":" item))

;; Note: Data-driven development emphasizes separating code and data,
;; allowing configuration and behavior to be defined declaratively.

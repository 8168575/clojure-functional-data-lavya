;; Task 6: Error Handling
;; This file demonstrates exception handling and error management in Clojure.
;; Clojure uses try-catch-finally blocks similar to Java, and provides ex-info for custom exceptions.

;; Basic try-catch for division by zero
(try
  (/ 10 0)
  (catch ArithmeticException e
    (println "Arithmetic error:" (.getMessage e))))

;; Catching general exceptions
(try
  (throw (Exception. "Something went wrong"))
  (catch Exception e
    (println "Caught exception:" (.getMessage e)))
  (finally
    (println "Cleanup code always runs")))

;; Using ex-info for structured error data
(try
  (throw (ex-info "Invalid input" {:type :validation :field :age}))
  (catch clojure.lang.ExceptionInfo e
    (println "Error type:" (:type (ex-data e)))
    (println "Field:" (:field (ex-data e)))
    (println "Message:" (.getMessage e))))

;; Handling multiple exception types
(defn safe-divide [a b]
  (try
    (/ a b)
    (catch ArithmeticException e
      (println "Division by zero attempted")
      nil)
    (catch Exception e
      (println "Other error:" (.getMessage e))
      nil)))

(println "Safe divide 10/2:" (safe-divide 10 2))
(println "Safe divide 10/0:" (safe-divide 10 0))

;; Using with-open for resource management (automatic cleanup)
;; Example with a mock resource
(defn process-file [filename]
  (try
    (println "Opening file:" filename)
    ;; Simulate file processing
    (if (= filename "nonexistent.txt")
      (throw (Exception. "File not found"))
      (println "Processing file content"))
    (catch Exception e
      (println "Error processing file:" (.getMessage e)))
    (finally
      (println "Closing file:" filename))))

(process-file "data.txt")
(process-file "nonexistent.txt")

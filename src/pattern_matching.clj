;; Task 5: Pattern Matching & Restructuring
;; This file demonstrates pattern matching and data restructuring in Clojure using destructuring.
;; Clojure uses destructuring in bindings to extract and restructure data from collections.

;; Vector Destructuring
(defn describe-coordinates [[x y]]
  "Destructures a vector into x and y."
  (println "X:" x ", Y:" y))

(describe-coordinates [10 20])

;; Ignoring elements with _
(defn first-and-third [[first _ third]]
  (println "First:" first ", Third:" third))

(first-and-third [1 2 3 4])

;; Map Destructuring
(defn greet-person [{:keys [name age city]}]
  "Destructures a map using :keys."
  (println "Hello" name ", you are" age "years old from" city))

(greet-person {:name "Alice" :age 30 :city "New York"})

;; Destructuring with defaults
(defn greet-with-defaults [{:keys [name age] :or {name "Unknown" age 0}}]
  (println "Hello" name ", age" age))

(greet-with-defaults {:name "Bob"})
(greet-with-defaults {})

;; Nested Destructuring
(defn process-nested [[{:keys [name]} {:keys [value]}]]
  (println "Name:" name ", Value:" value))

(process-nested [{:name "Item1"} {:value 100}])

;; Destructuring in let bindings
(let [[a b c] [1 2 3]
      {:keys [x y]} {:x 10 :y 20}]
  (println "Vector:" a b c)
  (println "Map:" x y))

;; Function with rest parameters
(defn sum-rest [first & rest]
  (println "First:" first ", Rest sum:" (reduce + rest)))

(sum-rest 1 2 3 4 5)

;; Note: For more advanced pattern matching, libraries like core.match can be used,
;; but Clojure's destructuring covers most common cases.

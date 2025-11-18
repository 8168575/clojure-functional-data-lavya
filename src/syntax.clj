;; Task 2: Basic Syntax & Data Structures
;; This file demonstrates Clojure's basic syntax and core data structures: variables, lists, vectors, maps, and sets.
;; Examples include defining and printing each type.

;; Variables: Immutable bindings
(def my-var "Hello, Clojure!")
(println "Variable:" my-var)

;; Lists: Immutable sequences, often used for code
(def my-list '(1 2 3 4 5))
(println "List:" my-list)
(println "First element of list:" (first my-list))
(println "Rest of list:" (rest my-list))

;; Vectors: Indexed, efficient random access
(def my-vector [10 20 30 40 50])
(println "Vector:" my-vector)
(println "Element at index 2:" (get my-vector 2))
(println "Count of vector:" (count my-vector))

;; Maps: Key-value pairs, like dictionaries
(def my-map {:name "Alice" :age 30 :city "New York"})
(println "Map:" my-map)
(println "Value for :name:" (:name my-map))
(println "Keys:" (keys my-map))
(println "Values:" (vals my-map))

;; Sets: Unique collections
(def my-set #{1 2 3 4 5})
(println "Set:" my-set)
(println "Contains 3?:" (contains? my-set 3))
(println "Add element:" (conj my-set 6))

;; Additional examples
;; Keywords: Symbolic identifiers
(def my-keyword :example)
(println "Keyword:" my-keyword)

;; Strings and numbers
(def my-string "Clojure is fun!")
(def my-number 42)
(println "String:" my-string)
(println "Number:" my-number)

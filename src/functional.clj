;; Task 3: Functional Programming Concepts
;; This file demonstrates key functional programming concepts in Clojure: pure functions, immutability, and higher-order functions.

;; Pure Functions: Functions that have no side effects and always return the same output for the same input.
(defn add [a b]
  "A pure function that adds two numbers."
  (+ a b))

(println "Pure function example: (add 5 3) =" (add 5 3))

;; Immutability: Data structures in Clojure are immutable. Operations create new structures.
(def original-vector [1 2 3])
(println "Original vector:" original-vector)

;; Attempting to "modify" creates a new vector
(def new-vector (conj original-vector 4))
(println "New vector after conj:" new-vector)
(println "Original vector unchanged:" original-vector)

;; Higher-Order Functions: Functions that take other functions as arguments or return functions.
(defn apply-twice [f x]
  "Applies function f to x twice."
  (f (f x)))

(println "Higher-order function: (apply-twice inc 5) =" (apply-twice inc 5))

;; Using built-in higher-order functions
(def numbers [1 2 3 4 5])
(println "Numbers:" numbers)
(println "Mapped (double each):" (map #(* 2 %) numbers))
(println "Filtered (even numbers):" (filter even? numbers))

;; Function composition
(defn compose [f g]
  "Composes two functions."
  (fn [x] (f (g x))))

(def double-then-inc (compose inc #(* 2 %)))
(println "Function composition: (double-then-inc 3) =" (double-then-inc 3))

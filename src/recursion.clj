;; Task 4: Recursion & Sequence Operations
;; This file demonstrates recursive functions and sequence operations in Clojure.
;; Recursion is a key technique in functional programming, and Clojure provides efficient sequence operations.

;; Recursive factorial function
(defn factorial [n]
  "Calculates factorial using recursion."
  (if (<= n 1)
    1
    (* n (factorial (dec n)))))

(println "Factorial of 5:" (factorial 5))

;; Recursive Fibonacci sequence
(defn fibonacci [n]
  "Calculates nth Fibonacci number recursively."
  (cond
    (= n 0) 0
    (= n 1) 1
    :else (+ (fibonacci (- n 1)) (fibonacci (- n 2)))))

(println "Fibonacci 10:" (fibonacci 10))

;; Tail-recursive version for efficiency
(defn fibonacci-tail [n]
  "Tail-recursive Fibonacci."
  (loop [a 0 b 1 cnt n]
    (if (= cnt 0)
      a
      (recur b (+ a b) (dec cnt)))))

(println "Fibonacci 10 (tail-recursive):" (fibonacci-tail 10))

;; Recursive sum of a list
(defn sum-list [lst]
  "Sums elements of a list recursively."
  (if (empty? lst)
    0
    (+ (first lst) (sum-list (rest lst)))))

(println "Sum of [1 2 3 4 5]:" (sum-list [1 2 3 4 5]))

;; Sequence operations: map, filter, reduce

;; Map: Apply function to each element
(def numbers [1 2 3 4 5])
(println "Original numbers:" numbers)
(println "Squared:" (map #(* % %) numbers))

;; Filter: Select elements matching predicate
(println "Even numbers:" (filter even? numbers))

;; Reduce: Combine elements
(println "Sum with reduce:" (reduce + numbers))
(println "Product with reduce:" (reduce * numbers))

;; Combining operations
(def data [1 2 3 4 5 6 7 8 9 10])
(println "Data:" data)
(println "Sum of squares of even numbers:"
         (reduce + (map #(* % %) (filter even? data))))

;; Recursive function to find maximum in a list
(defn find-max [lst]
  "Finds maximum in a list recursively."
  (if (= (count lst) 1)
    (first lst)
    (max (first lst) (find-max (rest lst)))))

(println "Max in [3 1 4 1 5 9 2 6]:" (find-max [3 1 4 1 5 9 2 6]))

;; Lazy sequences with recursion
(defn lazy-fibo []
  "Generates infinite lazy Fibonacci sequence."
  (lazy-seq
   (cons 0
         (lazy-seq
          (cons 1
                (map + (lazy-fibo) (rest (lazy-fibo))))))))

(println "First 10 Fibonacci numbers:" (take 10 (lazy-fibo)))

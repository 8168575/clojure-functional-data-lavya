;; Task 9: Data Transformation with Transducers
;; This file demonstrates data transformation using transducers for efficiency.
;; Transducers are composable algorithmic transformations that can work on any reducible collection.

;; Basic transducer examples

;; Mapping transducer
(def double-xf (map #(* 2 %)))
(println "Double transducer on [1 2 3]:" (transduce double-xf + [1 2 3]))

;; Filtering transducer
(def even-xf (filter even?))
(println "Filter even on [1 2 3 4 5]:" (transduce even-xf conj [] [1 2 3 4 5]))

;; Composed transducer
(def double-even-xf (comp (filter even?) (map #(* 2 %))))
(println "Double even numbers:" (transduce double-even-xf + [1 2 3 4 5]))

;; Taking transducer
(def take-3-xf (take 3))
(println "Take 3:" (transduce take-3-xf conj [] (range 10)))

;; Complex composition
(def process-xf
  (comp
   (filter #(> % 5))
   (map #(* % %))
   (take 5)))

(println "Process (filter >5, square, take 5):" (transduce process-xf conj [] (range 20)))

;; Using transducers with different contexts

;; With sequences
(println "Sequence with transducer:" (sequence double-even-xf [1 2 3 4 5 6]))

;; With into
(println "Into with transducer:" (into [] double-even-xf [1 2 3 4 5 6]))

;; With reduce
(println "Reduce with transducer:" (transduce double-even-xf + 0 [1 2 3 4 5 6]))

;; Custom transducer example
(defn multiply-by [n]
  "Creates a transducer that multiplies by n."
  (map #(* % n)))

(def multiply-by-3-xf (multiply-by 3))
(println "Multiply by 3:" (transduce multiply-by-3-xf conj [] [1 2 3]))

;; Stateful transducer (partition)
(def partition-2-xf (partition-all 2))
(println "Partition into pairs:" (transduce partition-2-xf conj [] [1 2 3 4 5]))

;; Efficiency demonstration
(def large-data (range 100000))

;; Without transducers (multiple passes)
(time
 (let [result (->> large-data
                   (filter even?)
                   (map #(* % 2))
                   (take 10)
                   (reduce +))]
   (println "Without transducers:" result)))

;; With transducers (single pass)
(time
 (let [xf (comp (filter even?) (map #(* % 2)) (take 10))
       result (transduce xf + large-data)]
   (println "With transducers:" result)))

;; Note: Transducers provide better performance by composing transformations
;; into a single reducing function, avoiding intermediate collections.

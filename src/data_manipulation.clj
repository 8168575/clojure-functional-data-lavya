;; Task 8: Data Manipulation with Sequences
;; This file demonstrates manipulating datasets using Clojure's built-in sequence functions.
;; Sequences are lazy and composable, allowing efficient data processing.

;; Sample dataset
(def employees
  [{:name "Alice" :age 30 :department "Engineering" :salary 70000}
   {:name "Bob" :age 25 :department "Marketing" :salary 50000}
   {:name "Charlie" :age 35 :department "Engineering" :salary 80000}
   {:name "Diana" :age 28 :department "HR" :salary 55000}
   {:name "Eve" :age 32 :department "Engineering" :salary 75000}])

(println "Original dataset:")
(doseq [emp employees]
  (println emp))

;; Filter employees in Engineering
(def engineers (filter #(= (:department %) "Engineering") employees))
(println "\nEngineers:")
(doseq [emp engineers]
  (println (:name emp)))

;; Map to get names and salaries
(def name-salary-pairs (map #(select-keys % [:name :salary]) employees))
(println "\nName-Salary pairs:")
(doseq [pair name-salary-pairs]
  (println pair))

;; Calculate average salary
(def salaries (map :salary employees))
(def total-salary (reduce + salaries))
(def avg-salary (/ total-salary (count employees)))
(println "\nAverage salary:" avg-salary)

;; Sort by age
(def sorted-by-age (sort-by :age employees))
(println "\nSorted by age:")
(doseq [emp sorted-by-age]
  (println (:name emp) (:age emp)))

;; Group by department
(def grouped-by-dept (group-by :department employees))
(println "\nGrouped by department:")
(doseq [[dept emps] grouped-by-dept]
  (println dept ":" (map :name emps)))

;; Find employee with max salary
(def max-salary-emp (apply max-key :salary employees))
(println "\nEmployee with max salary:" (:name max-salary-emp) (:salary max-salary-emp))

;; Chain operations: Filter engineers, increase salary by 10%, sort by new salary
(def updated-engineers
  (->> employees
       (filter #(= (:department %) "Engineering"))
       (map #(update % :salary (fn [s] (* s 1.1))))
       (sort-by :salary >)))

(println "\nUpdated engineers (10% raise, sorted by salary desc):")
(doseq [emp updated-engineers]
  (println (:name emp) (:salary emp)))

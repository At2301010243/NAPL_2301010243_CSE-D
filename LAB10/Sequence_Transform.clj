
(println "===== CLOJURE SEQUENCE TRANSFORMATIONS =====")

;; Two input collections
(def collection1 [1 2 3 4 5 6 7 8 9 10])
(def collection2 '(2 4 6 8 10 12 14 16))

;; =====================================
;; 1. MAP - SQUARE EACH ELEMENT
;; =====================================

(println "\n1. MAP - SQUARE NUMBERS")

(println "Original Collection 1:" collection1)
(println "Squared Collection 1:"
         (map #(* % %) collection1))

(println "Original Collection 2:" collection2)
(println "Squared Collection 2:"
         (map #(* % %) collection2))


;; =====================================
;; 2. FILTER - SELECT EVEN NUMBERS
;; =====================================

(println "\n2. FILTER - EVEN NUMBERS")

(println "Even Numbers from Collection 1:"
         (filter even? collection1))

(println "Even Numbers from Collection 2:"
         (filter even? collection2))


;; =====================================
;; 3. REDUCE - CALCULATE SUM
;; =====================================

(println "\n3. REDUCE - SUM OF NUMBERS")

(println "Sum of Collection 1:"
         (reduce + collection1))

(println "Sum of Collection 2:"
         (reduce + collection2))


;; =====================================
;; 4. TAKE AND DROP
;; =====================================

(println "\n4. TAKE AND DROP")

(println "First 4 Elements:"
         (take 4 collection1))

(println "Remaining Elements after dropping 4:"
         (drop 4 collection1))

(println "First 3 Elements of Collection 2:"
         (take 3 collection2))

(println "Remaining Elements of Collection 2:"
         (drop 3 collection2))


;; =====================================
;; 5. THREADING MACRO ->>
;; =====================================

(println "\n5. THREADING MACRO DEMONSTRATION")

;; Chain filter, map and take
(def result1
  (->> collection1
       (filter even?)
       (map #(* % %))
       (take 3)))

(println "Collection 1 Result:" result1)

(def result2
  (->> collection2
       (filter even?)
       (map #(* % %))
       (take 4)))

(println "Collection 2 Result:" result2)


;; =====================================
;; END OF PROGRAM
;; =====================================

(println "\nAll sequence operations completed successfully!")

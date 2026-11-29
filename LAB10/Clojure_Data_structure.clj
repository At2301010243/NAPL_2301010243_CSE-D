
(println "===== CLOJURE IMMUTABLE DATA STRUCTURES =====")


;; =================================
;; 1. LIST OPERATIONS
;; =================================

(println "\n1. LIST OPERATIONS")

(def original-list '(10 20 30 40))

(println "Original List:" original-list)

;; First element
(println "First Element:" (first original-list))

;; Remaining elements
(println "Rest of List:" (rest original-list))

;; Add element
(def new-list (conj original-list 5))

(println "New List:" new-list)

;; Show immutability
(println "Original List Unchanged:" original-list)


;; =================================
;; 2. VECTOR OPERATIONS
;; =================================

(println "\n2. VECTOR OPERATIONS")

(def original-vector [10 20 30 40])

(println "Original Vector:" original-vector)

;; Add element
(def new-vector (conj original-vector 50))

(println "New Vector:" new-vector)

;; Get element by index
(println "Element at Index 2:" (get original-vector 2))

;; Count elements
(println "Vector Count:" (count original-vector))

;; Show immutability
(println "Original Vector Unchanged:" original-vector)


;; =================================
;; 3. MAP OPERATIONS
;; =================================

(println "\n3. MAP OPERATIONS")

(def original-map
  {:name "Rahul"
   :age 21
   :course "CSE"})

(println "Original Map:" original-map)

;; Get value
(println "Student Name:" (get original-map :name))

;; Add or update key
(def updated-map (assoc original-map :age 22))

(println "Updated Map:" updated-map)

;; Remove key
(def new-map (dissoc original-map :course))

(println "Map after dissoc:" new-map)

;; Show immutability
(println "Original Map Unchanged:" original-map)


;; =================================
;; 4. SET OPERATIONS
;; =================================

(println "\n4. SET OPERATIONS")

(def original-set #{10 20 30 40})

(println "Original Set:" original-set)

;; Add element
(def added-set (conj original-set 50))

(println "Set after conj:" added-set)

;; Remove element
(def removed-set (disj original-set 20))

(println "Set after disj:" removed-set)

;; Check element
(println "Contains 30:" (contains? original-set 30))

;; Show immutability
(println "Original Set Unchanged:" original-set)


;; =================================
;; END OF PROGRAM
;; =================================

(println "\nAll operations completed successfully!")

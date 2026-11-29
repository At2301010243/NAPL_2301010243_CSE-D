
(println "===== JAVA INTEROPERABILITY IN CLOJURE =====")


;; =====================================
;; 1. CALL JAVA STATIC METHODS
;; =====================================

(println "\n1. JAVA STATIC METHODS")

;; Math/abs() returns absolute value
(println "Absolute Value:" (Math/abs -25))

;; Math/sqrt() calculates square root
(println "Square Root:" (Math/sqrt 64))

;; System/currentTimeMillis() returns current time
(println "Current Time in Milliseconds:"
         (System/currentTimeMillis))


;; =====================================
;; 2. CREATE JAVA OBJECT INSTANCES
;; =====================================

(println "\n2. JAVA OBJECT CREATION")

;; Create Java ArrayList
(def java-list (new java.util.ArrayList))

;; Create Java HashMap
(def java-map (new java.util.HashMap))

(println "Java ArrayList Created:" java-list)
(println "Java HashMap Created:" java-map)


;; =====================================
;; 3. INVOKE INSTANCE METHODS
;; =====================================

(println "\n3. JAVA INSTANCE METHODS")

;; Add elements to ArrayList
(.add java-list "Apple")
(.add java-list "Banana")
(.add java-list "Mango")

(println "ArrayList:" java-list)

;; Get element from ArrayList
(println "Element at Index 1:" (.get java-list 1))

;; Get ArrayList size
(println "ArrayList Size:" (.size java-list))

;; Add data to HashMap
(.put java-map "Name" "Rahul")
(.put java-map "Age" 21)
(.put java-map "Course" "CSE")

(println "HashMap:" java-map)

;; Retrieve HashMap value
(println "Student Name:" (.get java-map "Name"))

;; Remove an element
(.remove java-map "Age")

(println "HashMap after removing Age:" java-map)


;; =====================================
;; 4. CONVERT CLOJURE AND JAVA COLLECTIONS
;; =====================================

(println "\n4. COLLECTION CONVERSION")

;; Clojure vector
(def clojure-vector [10 20 30 40])

;; Convert Clojure vector to Java List
(def converted-java-list
  (java.util.ArrayList. clojure-vector))

(println "Clojure Vector:" clojure-vector)
(println "Java ArrayList:" converted-java-list)

;; Convert Java List back to Clojure vector
(def converted-clojure-vector
  (vec converted-java-list))

(println "Back to Clojure Vector:"
         converted-clojure-vector)

;; Clojure map to Java HashMap
(def clojure-map {:name "Rahul" :age 21})

(def converted-java-map
  (java.util.HashMap. clojure-map))

(println "Clojure Map:" clojure-map)
(println "Java HashMap:" converted-java-map)

;; Java HashMap to Clojure map
(def converted-clojure-map
  (into {} converted-java-map))

(println "Back to Clojure Map:"
         converted-clojure-map)


;; =====================================
;; END OF PROGRAM
;; =====================================

(println "\nJava Interoperability Completed Successfully!")


(ns exp23)

;; 1. ArithmeticException handling
(println "\n--- ArithmeticException ---")

(try
  (let [result (/ 10 0)]
    (println "Result:" result))

  (catch ArithmeticException e
    (println "Error:" (ex-message e))
    (println "Recovery: Cannot divide by zero. Using default value 0."))

  (finally
    (println "Arithmetic operation completed.")))


;; 2. NullPointerException handling
(println "\n--- NullPointerException ---")

(try
  (let [value nil]
    (println "Length:" (.length ^String value)))

  (catch NullPointerException e
    (println "Error: Null value encountered.")
    (println "Recovery: Using an empty string instead."))

  (finally
    (println "String operation completed.")))


;; 3. Custom exception using ex-info
(defn validate-age [age]
  (when (< age 18)
    (throw
     (ex-info
      "Age must be at least 18."
      {:error-code 1001
       :provided-age age
       :minimum-age 18})))
  (println "Age validation successful."))


;; 4. Handling custom exception and graceful recovery
(println "\n--- Custom Exception ---")

(try
  (validate-age 16)

  (catch clojure.lang.ExceptionInfo e
    (println "Error:" (ex-message e))
    (println "Error Details:" (ex-data e))
    (println "Recovery: Please enter an age of 18 or above."))

  (finally
    (println "Age validation process completed.")))


(println "\n--- Program Finished ---")

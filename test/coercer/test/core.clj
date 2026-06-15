(ns coercer.test.core
  (:import [clojure.lang Keyword Symbol]
           [org.joda.time DateTime]
           [java.util Date]
           [java.time Instant])
  (:use clojure.test
        coercer.core
        [clj-time.core :only (date-time)]
        [clj-time.coerce :only (to-date)]))

(deftest coerce-test
  (testing "basic types"
    (are [t x y] (= (coerce x t) y)
      String "a" "a"
      String 1 "1"
      Integer "1" 1
      Long "1" (long 1)
      Double "1.0" 1.0
      String :a "a"
      String :a/b "a/b"
      Keyword "a" :a
      Keyword "a/b" :a/b
      Symbol "a" 'a))
  (testing "dates and times"
    (let [dt (date-time 2012 04 16 10 36 23)
          d (to-date dt)
          i (Instant/parse "2012-04-16T10:36:23.000Z")]
      (are [t x y] (= (coerce x t) y)
        String   dt "2012-04-16T10:36:23.000Z"
        Date     dt d
        DateTime "2012-04-16T10:36:23.000Z" dt
        Long     dt 1334572583000
        DateTime 1334572583000 dt
        Long     (to-date dt) 1334572583000
        Date     1334572583000 d
        DateTime "2012-04-16T10:36:23.000Z" dt
        Long     dt 1334572583000
        DateTime 1334572583000 dt
        Long     d 1334572583000
        Date     1334572583000 d
        Instant  d i
        Instant  dt i
        String   i "2012-04-16T10:36:23Z"
        Date     i d
        DateTime i dt
        Long     i 1334572583000)))
  (testing "primitive arrays"
    (are [t x y] (= (seq (coerce x t)) (seq y))
      bytes "a" (.getBytes "a")
      byte-array "a" (.getBytes "a"))
    (are [t x y] (= (coerce x t) y)
      String (.getBytes "a") "a"
      Integer (.getBytes "1") 1)))

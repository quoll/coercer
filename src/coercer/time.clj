(ns coercer.time
  (:import [java.time Instant]
           [java.time.format DateTimeFormatter DateTimeFormatterBuilder]
           [java.time.temporal ChronoField]))

(def ^DateTimeFormatter iso-unzoned  ;; documented as immutable and thread-safe
  (let [formatterb (doto (DateTimeFormatterBuilder.)
                     (.appendPattern "yyyy-MM-dd'T'HH:mm:ss")
                     (.appendFraction ChronoField/MICRO_OF_SECOND 0 6 true)
                     (.appendOffsetId))]
    (.toFormatter ^DateTimeFormatterBuilder formatterb)))

(defn parse-instant
  ^Instant [^String s]
  (Instant/from (.parse iso-unzoned s)))

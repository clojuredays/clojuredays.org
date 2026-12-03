(ns dcd-website.core
  (:require [dcd-website.html :as html]
            [dcd-website.nav :refer [page-ctas current-event-ctas]]
            [dcd-website.dcd2016 :refer [dcd2016-website-structure]]
            [dcd-website.dcd2017 :refer [dcd2017-website-structure]]
            [dcd-website.dcd2018 :refer [dcd2018-website-structure]]
            [dcd-website.dcd2019 :refer [dcd2019-website-structure]]
            [dcd-website.dcd2020 :refer [dcd2020-website-structure]]
            [dcd-website.dcd2022 :refer [dcd2022-website-structure]]
            [dcd-website.dcd2026 :refer [dcd2026-website-structure]]
            [dcd-website.dcd2027 :refer [dcd2027-website-structure]]
            ;; to be used when there are no further conferences scheduled:
            ;;[dcd-website.upcoming :refer [upcoming-website-structure]]
            )
  (:gen-class))

;; the event the home page is about
(def current-event dcd2027-website-structure)

(defn- archive [structure file-name]
  (assoc structure
         :file-name file-name
         :nav-ctas  (current-event-ctas current-event)))

(defn- current [structure]
  (assoc structure
         :file-name "index"
         :nav-ctas  (page-ctas (:main-component structure))))

(defn pages
  "returns all the pages that need to be generated"
  []
  [(archive dcd2016-website-structure "dcd2016")
   (archive dcd2017-website-structure "dcd2017")
   (archive dcd2018-website-structure "dcd2018")
   (archive dcd2019-website-structure "dcd2019")
   (archive dcd2020-website-structure "dcd2020")
   (archive dcd2022-website-structure "dcd2022")
   (archive dcd2026-website-structure "dcd2026")
   (current current-event)])

(defn -main [& _args]
  (println "Starting")
  (doseq [page (pages)] (html/to-html page))
  (println "Complete"))

(comment
  (-main))

(ns dcd-website.core
  (:require [dcd-website.html :as html]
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

(defn pages
  "returns all the pages that need to be generated"
  []
  [(assoc dcd2016-website-structure :file-name "dcd2016")
   (assoc dcd2017-website-structure :file-name "dcd2017")
   (assoc dcd2018-website-structure :file-name "dcd2018")
   (assoc dcd2019-website-structure :file-name "dcd2019")
   (assoc dcd2020-website-structure :file-name "dcd2020")
   (assoc dcd2022-website-structure :file-name "dcd2022")
   (assoc dcd2026-website-structure :file-name "dcd2026")
   (assoc dcd2027-website-structure :file-name "index")])

(defn -main [& _args]
  (println "Starting")
  (doseq [page (pages)] (html/to-html page))
  (println "Complete"))

(comment
  (-main))

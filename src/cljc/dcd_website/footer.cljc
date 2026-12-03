(ns dcd-website.footer)

(def dcd-team
  [["Carlo Sciolla"      "https://codehopper.nl"]
   ["Joost Diepenmaat"   "https://jomco.nl/"]
   ["Remco van 't Veer" "https://jomco.nl/"]])

(def past-editions
  ["2026" "2022" "2020" "2019" "2018" "2017" "2016"])

(defn footer-component []
  [:footer#archive.footer
   [:div.footer-inner
    [:div.footer-brand
     [:img {:src "img/2019/logo.svg" :alt "" :width 56 :height 56}]
     [:span "Dutch Clojure Days"]]

    [:div.col
     [:h3 "Official contacts"]
     [:a {:href "mailto:events@clojuredays.org"} "events@clojuredays.org"]
     [:a {:href "https://twitter.com/clojuredays"} "@clojuredays"]
     [:a {:rel "me" :href "https://functional.cafe/@clojuredays"}
      "@clojuredays@functional.cafe"]]

    [:div.col
     [:h3 "ClojureDays foundation"]
     (for [[name link] dcd-team]
       [:a {:href link :target :_blank} name])]

    [:div.col
     [:h3 "Design & Art"]
     [:a {:href "https://artistlubov.cohart.com/" :target :_blank} "Lubov Soltan"]]

    [:div.col
     [:h3 "Past editions"]
     [:div.editions
      (for [year past-editions]
        [:a {:href (str "dcd" year ".html")} year])]]]])

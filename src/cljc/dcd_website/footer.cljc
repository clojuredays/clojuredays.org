(ns dcd-website.footer)

(def dcd-team
  [["Carlo Sciolla"      "https://codehopper.nl"]
   ["Joost Diepenmaat"   "https://jomco.nl/"]
   ["Kirill Salykin"     "https://www.linkedin.com/in/kirill-salykin/"]])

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
     [:a {:href "https://x.com/clojuredays"} "@clojuredays"]
     [:a {:rel "me" :href "https://functional.cafe/@clojuredays"}
      "@clojuredays@functional.cafe"]
     [:a {:href "https://bsky.app/profile/clojuredays.bsky.social"}
      "@clojuredays.bsky.social"]]

    [:div.col
     [:h3 "ClojureDays foundation"]
     (for [[name link] dcd-team]
       [:a {:href link :target :_blank} name])]

    [:div.col
     [:h3 "Design & Art"]
     [:a {:href "https://artistlubov.square.site/" :target :_blank} "Lubov Soltan"]]

    [:div.col
     [:h3 "Past editions"]
     [:div.editions
      (for [year past-editions]
        [:a {:href (str "dcd" year ".html")} year])]]]])

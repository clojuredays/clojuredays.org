(ns dcd-website.dcd2027
  (:require [dcd-website.location :refer [wesopa-location-component]]
            [dcd-website.coc :refer [code-of-conduct-component]]))

(defn about-component []
  [:div#about
   [:h2 "About DCD 2027"]
   [:p "The Annual International Gathering of Clojure Enthusiasts and Practitioners in the Netherlands! We welcome you to the 7th edition of our " [:b "free "] " and non-profit Clojure conference organised by the community, for the community with a full day of amazing talks in a friendly welcoming atmosphere."]])

(defn when-component []
  [:div#date
   [:h2 "When?"]
   [:p "Dutch Clojure Days is scheduled to happen on "
    [:time {:date-time "2027-05-15"}
     [:b " Saturday, May 15th, 2027"]] "."]])

(defn where-component []
  [:div#location
   [:h2 "Where?"]
   (wesopa-location-component)])

(defn cfp-component []
  [:div#cfp
   [:h2 "Call for Proposals"]
   [:p "Our CFP will be open from "
    [:b "December 20th, 2026 "]
    [:span "until "]
    [:b "February 20th, 2027."]]
   [:p "Are you involved in in the Clojure ecosystem? Are you proud of a
project you're working on?"]
   [:p "Come and present at the Dutch Clojure Days 2027 Conference! Your
solution can be absurd, incredibly practical or make the world a
better place. Show your warm Clojure-knitted sweaters, exciting live
music setup, break-through open source tools, community work or
perfectly executed business solution. If you're passionate about it,
we want to hear about it!"]
   [:p "Your presentation can be a short, 7 minute lightning talk, or a full 35 minute presentation."]
   [:p "From December 20th, 2026 you can submit your proposal at " [:a {:href "https://sessionize.com/dutch-clojure-days-2027"} "Sessionize"] "."]])

(defn main-component []
  [:article.main
   (about-component)
   (when-component)
   (where-component)
   (cfp-component)
   [:div#behave
    [:h2 "Code of Conduct"]
    (code-of-conduct-component)]])

(def dcd2027-website-structure
  {:title          "Dutch Clojure Days 2027"
   :main-component (main-component)})

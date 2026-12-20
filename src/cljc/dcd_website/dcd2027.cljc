(ns dcd-website.dcd2027
  (:require [dcd-website.location :refer [wesopa-location-component]]
            [dcd-website.coc :refer [code-of-conduct-component]]))

(def sessionize-url "https://sessionize.com/dutch-clojure-days-2027")

;; Which blocks are shown on the page. The CTAs in the top navigation follow
;; whatever is rendered, so these are the only switches to flip.
(def show-cfp? true)
(def tickets-url nil) ;; set to the Eventbrite URL once registration opens

(def hero-facts
  [["Saturday, May 15th, 2027" "A full day of Clojure talks"]
   ["City of Wesopa, Weesp"    "Herengracht 23, 1382 AG Weesp"]
   ["Free, by the community"   "9th edition, non-profit"]])

(defn about-component []
  [:section#about.band.band-accent
   [:div.about-grid
    [:p.lead "A free, full day of Clojure talks, organised by the community for the community."]
    [:div
     [:p "The Annual International Gathering of Clojure Enthusiasts and Practitioners in the Netherlands! We welcome you to the 9th edition of our " [:b "free"] " and non-profit Clojure conference organised by the community, for the community with a full day of amazing talks in a friendly welcoming atmosphere."]
     [:p "Dutch Clojure Days 2027 is scheduled to happen on "
      [:time {:date-time "2027-05-15"} [:b "Saturday, May 15th, 2027"]] "."]
     [:div.actions
      (when tickets-url [:a.btn.btn-light {:href "#tickets"} "Get your free ticket"])
      (when show-cfp? [:a.btn {:class (if tickets-url "btn-outline" "btn-light") :href "#cfp"} "Submit a talk"])
      [:a.btn.btn-outline {:href "#location"} "See the venue"]]]]])

(defn tickets-component []
  [:section#tickets.band
   [:h2 "Tickets"]
   [:div.prose
    [:p "Registrations are open and free of charge. Go ahead and "
     [:a {:href tickets-url} "get your ticket now!"]]]])

(defn cfp-component []
  [:section#cfp.band
   [:h2 "Call for Proposals"]
   [:div.prose
    [:p "Our CFP will be open from "
     [:b "December 20th, 2026"]
     " until "
     [:b "February 20th, 2027"] "."]
    [:p "Are you involved in in the Clojure ecosystem? Are you proud of a
project you're working on?"]
    [:p "Come and present at the Dutch Clojure Days 2027 Conference! Your
solution can be absurd, incredibly practical or make the world a
better place. Show your warm Clojure-knitted sweaters, exciting live
music setup, break-through open source tools, community work or
perfectly executed business solution. If you're passionate about it,
we want to hear about it!"]
    [:p "Your presentation can be a short, 7 minute lightning talk, or a full 35 minute presentation."]
    [:p "From December 20th, 2026 you can submit your proposal at " [:a {:href sessionize-url} "Sessionize"] "."]]])

(defn where-component []
  [:section#location.band
   [:h2 "Venue"]
   [:div.venue
    (wesopa-location-component)]])

(def sponsor-packages
  [["partner"   "Partner package"]
   ["sponsor"   "Sponsor package"]
   ["supporter" "Supporter package"]])

(defn sponsor-packages-component []
  [:section#packages.band
   [:h2 "Sponsorship Packages"]
   [:div.prose
    [:p "Want to join us in spreading the Clojure love? We'd be thrilled to have you as a sponsor! We've got three awesome sponsorship packages designed to fit every budget:"]]
   [:div.packages
    (for [[pkg alt] sponsor-packages
          :let [src (str "img/2027/" pkg ".svg")]]
      [:a.package {:href src :target "_blank"}
       [:img {:src src :alt alt :loading "lazy"}]])]
   [:div.prose
    [:p "If you want to support and engage with the Dutch Clojure Days community, please get in touch via email at " [:a {:href "mailto:events@clojuredays.org"} "events@clojuredays.org"] "."]]])

(defn main-component []
  [:main.main
   (about-component)
   (when tickets-url (tickets-component))
   (when show-cfp? (cfp-component))
   (where-component)
   (sponsor-packages-component)
   [:section#behave.band
    [:h2 "Code of Conduct"]
    [:div.prose (code-of-conduct-component)]]])

(def dcd2027-website-structure
  {:title          "Dutch Clojure Days 2027"
   :short-title    "DCD 2027"
   :hero-facts     hero-facts
   :main-component (main-component)})

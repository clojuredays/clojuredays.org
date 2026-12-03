(ns dcd-website.nav)

(def ^:private sections
  [["About"           "/#about"]
   ["Call for proposals" "/#cfp"]
   ["Venue"           "/#location"]
   ["Code of conduct" "/#behave"]
   ["Archive"         "#archive"]])

(defn nav-component []
  [:nav#topnav.topnav {:aria-label "Main"}
   [:a.brand {:href "/"}
    [:img {:src "img/2019/logo.svg" :alt "" :width 44 :height 44}]
    [:span "DCD27"]]
   [:button.nav-toggle {:type          "button"
                        :aria-expanded "false"
                        :aria-controls "nav-links"
                        :onclick       "toggleNav()"}
    [:span.bar] [:span.bar] [:span.bar]
    [:span.sr-only "Menu"]]
   [:div#nav-links.nav-links
    [:ul
     (for [[label href] sections]
       [:li [:a {:href href :onclick "closeNav()"} label]])]
    [:a.btn.btn-accent {:href "/#cfp" :onclick "closeNav()"} "Submit a talk"]]])

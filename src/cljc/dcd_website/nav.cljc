(ns dcd-website.nav
  (:require [dcd-website.footer :refer [past-editions]]))

(def ^:private sections
  [["About"              "/#about"]
   ["Call for proposals" "/#cfp"]
   ["Venue"              "/#location"]
   ["Code of conduct"    "/#behave"]])

(defn- archive-menu
  "Disclosure menu listing the past editions: a dropdown on desktop, an
  inline expandable grid inside the hamburger panel on mobile."
  []
  [:li.archive
   [:button.archive-toggle {:type          "button"
                            :aria-expanded "false"
                            :aria-controls "archive-menu"
                            :onclick       "toggleArchive()"}
    "Archive"
    [:svg.caret {:viewBox "0 0 24 24" :width 16 :height 16 :aria-hidden "true"}
     [:path {:d "M6 9l6 6 6-6" :fill "none" :stroke "currentColor"
             :stroke-width 2.5 :stroke-linecap "round" :stroke-linejoin "round"}]]]
   [:div#archive-menu.archive-menu
    [:span.archive-heading "Past editions"]
    [:ul
     (for [year past-editions]
       [:li [:a {:href (str "dcd" year ".html") :onclick "closeNav()"} year]])]]])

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
       [:li [:a {:href href :onclick "closeNav()"} label]])
     (archive-menu)]
    [:a.btn.btn-accent {:href "/#cfp" :onclick "closeNav()"} "Submit a talk"]]])

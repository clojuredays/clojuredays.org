(ns dcd-website.main
  (:require [dcd-website.nav :refer [nav-component]]
            [dcd-website.footer :refer [footer-component]]))

(defn content [header-component main-component]
  [:div.site
   (nav-component)
   header-component
   main-component
   (footer-component)])

(ns dcd-website.main
  (:require [dcd-website.nav :refer [nav-component]]
            [dcd-website.footer :refer [footer-component]]))

(defn content [header-component main-component nav-ctas]
  [:div.site
   (nav-component nav-ctas)
   header-component
   main-component
   (footer-component)])

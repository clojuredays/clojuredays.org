(ns dcd-website.nav
  (:require [clojure.string :as string]
            [dcd-website.footer :refer [past-editions]]))

(def ^:private sections
  [["About"              "/#about"]
   ["Call for proposals" "/#cfp"]
   ["Venue"              "/#location"]
   ["Sponsorship"        "/#packages"]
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

(defn- element-ids
  "All the ids used in a hiccup tree, from both `:tag#id` keywords and
  `{:id ...}` attribute maps."
  [tree]
  (->> (tree-seq coll? seq tree)
       (keep (fn [node]
               (cond
                 (keyword? node) (second (re-find #"#([^.#]+)" (name node)))
                 (map? node)     (some-> (:id node) name))))
       set))

(defn page-ctas
  "Calls to action for the current event, derived from the blocks that are
  actually rendered on the page: the CfP and/or the ticket registration."
  [main-component]
  (let [ids (element-ids main-component)]
    (cond-> []
      (ids "cfp")     (conj ["Submit a talk" "/#cfp"])
      (ids "tickets") (conj ["Get a free ticket" "/#tickets"]))))

(defn current-event-ctas
  "The only call to action on archive pages: go to the current event."
  [{:keys [short-title]}]
  [[(str "Go to " short-title) "/"]])

(defn- cta-buttons
  "The last CTA is the primary one (solid), any before it are secondary."
  [ctas]
  (when (seq ctas)
    [:div.nav-ctas
     (map-indexed
      (fn [i [label href]]
        [:a {:class   (string/join " " ["btn" (if (= i (dec (count ctas))) "btn-accent" "btn-ghost")])
             :href    href
             :onclick "closeNav()"}
         label])
      ctas)]))

(defn nav-component [ctas]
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
    (cta-buttons ctas)]])

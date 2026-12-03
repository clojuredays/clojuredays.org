(ns dcd-website.header
  (:require [clojure.string :as string]))

(defn- stacked-title
  "\"Dutch Clojure Days 2027\" as one word per line with the year right after
  the last word; the orange initials plus the year's last two digits spell
  \"DCD27\". Text content stays \"Dutch Clojure Days 2027\"."
  [title]
  (if-let [[_ event-name year] (re-matches #"(.+?)\s+(\d{4})" title)]
    (let [words (string/split event-name #"\s+")
          word  (fn [w] [[:span.initial (subs w 0 1)] (subs w 1)])]
      [:h1.hero-title.hero-title-stacked
       (interpose " "
                  (concat (for [w (butlast words)] (into [:span.line] (word w)))
                          [(into [:span.line]
                                 (concat (word (last words))
                                         [(str " " (subs year 0 2)) [:span.initial (subs year 2)]]))]))])
    [:h1.hero-title title]))

(defn header-component
  "The hero band: title over the canal houses illustration.

  When `facts` (a seq of [heading detail] pairs) is given, the hero fills the
  first screen (leaving the next section peeking in) and shows the facts plus
  a scroll cue. Without facts it renders as a compact band (archive pages)."
  ([title] (header-component title nil))
  ([title facts]
   [:header {:class (if facts "hero hero-full" "hero")}
    [:div.hero-text
     (if facts
       (stacked-title title)
       [:h1.hero-title title])
     (when facts
       [:dl#date.hero-facts
        (for [[heading detail] facts]
          [:div [:dt heading] [:dd detail]])])]
    [:div.hero-art
     [:img {:src "img/2026/canals.jpg"
            :alt "Hand-drawn Amsterdam canal houses"}]]
    (when facts
      [:a.scroll-cue {:href "#about" :aria-label "Scroll to the rest of the page"}
       [:svg {:viewBox "0 0 24 24" :width 24 :height 24 :aria-hidden "true"}
        [:path {:d "M6 9l6 6 6-6" :fill "none" :stroke "currentColor"
                :stroke-width 2.5 :stroke-linecap "round" :stroke-linejoin "round"}]]])]))

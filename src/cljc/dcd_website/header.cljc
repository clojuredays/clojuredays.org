(ns dcd-website.header)

(defn header-component
  "The hero band: title over the canal houses illustration.

  When `facts` (a seq of [heading detail] pairs) is given, the hero fills the
  first screen (leaving the next section peeking in) and shows the facts plus
  a scroll cue. Without facts it renders as a compact band (archive pages)."
  ([title] (header-component title nil))
  ([title facts]
   [:header {:class (if facts "hero hero-full" "hero")}
    [:div.hero-text
     [:h1.hero-title title]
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

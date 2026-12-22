(ns dcd-website.footer)

(def dcd-team
  [["Carlo Sciolla"      "https://codehopper.nl"]
   ["Joost Diepenmaat"   "https://jomco.nl/"]
   ["Kirill Salykin"     "https://www.linkedin.com/in/kirill-salykin/"]])

;; Brand marks for X, Mastodon and Bluesky from Simple Icons (CC0-1.0,
;; https://simpleicons.org); the envelope is a plain outline drawing.
(def ^:private icon-paths
  {:email    nil
   :x        "M14.234 10.162 22.977 0h-2.072l-7.591 8.824L7.251 0H.258l9.168 13.343L.258 24H2.33l8.016-9.318L16.749 24h6.993zm-2.837 3.299-.929-1.329L3.076 1.56h3.182l5.965 8.532.929 1.329 7.754 11.09h-3.182z"
   :mastodon "M23.268 5.313c-.35-2.578-2.617-4.61-5.304-5.004C17.51.242 15.792 0 11.813 0h-.03c-3.98 0-4.835.242-5.288.309C3.882.692 1.496 2.518.917 5.127.64 6.412.61 7.837.661 9.143c.074 1.874.088 3.745.26 5.611.118 1.24.325 2.47.62 3.68.55 2.237 2.777 4.098 4.96 4.857 2.336.792 4.849.923 7.256.38.265-.061.527-.132.786-.213.585-.184 1.27-.39 1.774-.753a.057.057 0 0 0 .023-.043v-1.809a.052.052 0 0 0-.02-.041.053.053 0 0 0-.046-.01 20.282 20.282 0 0 1-4.709.545c-2.73 0-3.463-1.284-3.674-1.818a5.593 5.593 0 0 1-.319-1.433.053.053 0 0 1 .066-.054c1.517.363 3.072.546 4.632.546.376 0 .75 0 1.125-.01 1.57-.044 3.224-.124 4.768-.422.038-.008.077-.015.11-.024 2.435-.464 4.753-1.92 4.989-5.604.008-.145.03-1.52.03-1.67.002-.512.167-3.63-.024-5.545zm-3.748 9.195h-2.561V8.29c0-1.309-.55-1.976-1.67-1.976-1.23 0-1.846.79-1.846 2.35v3.403h-2.546V8.663c0-1.56-.617-2.35-1.848-2.35-1.112 0-1.668.668-1.67 1.977v6.218H4.822V8.102c0-1.31.337-2.35 1.011-3.12.696-.77 1.608-1.164 2.74-1.164 1.311 0 2.302.5 2.962 1.498l.638 1.06.638-1.06c.66-.999 1.65-1.498 2.96-1.498 1.13 0 2.043.395 2.74 1.164.675.77 1.012 1.81 1.012 3.12z"
   :bluesky  "M5.202 2.857C7.954 4.922 10.913 9.11 12 11.358c1.087-2.247 4.046-6.436 6.798-8.501C20.783 1.366 24 .213 24 3.883c0 .732-.42 6.156-.667 7.037-.856 3.061-3.978 3.842-6.755 3.37 4.854.826 6.089 3.562 3.422 6.299-5.065 5.196-7.28-1.304-7.847-2.97-.104-.305-.152-.448-.153-.327 0-.121-.05.022-.153.327-.568 1.666-2.782 8.166-7.847 2.97-2.667-2.737-1.432-5.473 3.422-6.3-2.777.473-5.899-.308-6.755-3.369C.42 10.04 0 4.615 0 3.883c0-3.67 3.217-2.517 5.202-1.026"})

(defn- contact-icon
  "A decorative 24x24 icon drawn in `currentColor` (white in the footer)."
  [icon]
  [:svg.contact-icon {:viewBox "0 0 24 24" :width 18 :height 18 :aria-hidden "true" :focusable "false"}
   (if (= :email icon)
     [:g {:fill "none" :stroke "currentColor" :stroke-width 2 :stroke-linejoin "round" :stroke-linecap "round"}
      [:rect {:x 2.5 :y 4.5 :width 19 :height 15 :rx 2}]
      [:path {:d "m3 6.5 9 6.5 9-6.5"}]]
     [:path {:fill "currentColor" :d (icon-paths icon)}])])

(def ^:private contacts
  ;; [icon network href label rel]
  [[:email    "Email"    "mailto:events@clojuredays.org"                   "events@clojuredays.org"]
   [:x        "X"        "https://x.com/clojuredays"                       "@clojuredays"]
   [:mastodon "Mastodon" "https://functional.cafe/@clojuredays"            "@clojuredays@functional.cafe" "me"]
   [:bluesky  "Bluesky"  "https://bsky.app/profile/clojuredays.bsky.social" "@clojuredays.bsky.social"]])

(def past-editions
  ["2026" "2022" "2020" "2019" "2018" "2017" "2016"])

(defn footer-component []
  [:footer#archive.footer
   [:div.footer-inner
    [:div.footer-brand
     [:img {:src "img/2019/logo.svg" :alt "" :width 56 :height 56}]
     ;; one word per line on desktop (see .brand-name in main.scss)
     [:span.brand-name
      (interpose " " (for [word ["Dutch" "Clojure" "Days"]]
                       [:span [:span.initial (subs word 0 1)] (subs word 1)]))]]

    [:div.col
     [:h3 "Official contacts"]
     (for [[icon network href label rel] contacts]
       [:a.contact (cond-> {:href href} rel (assoc :rel rel))
        (contact-icon icon)
        [:span.sr-only (str network ": ")]
        label])]

    [:div.col
     [:h3 "ClojureDays foundation"]
     (for [[name link] dcd-team]
       [:a {:href link :target :_blank} name])]

    [:div.col
     [:h3 "Design & Art"]
     [:a {:href "https://www.behance.net/lubovsoltan" :target :_blank} "Lubov Soltan"]]

    [:div.col
     [:h3 "Past editions"]
     [:div.editions
      (for [year past-editions]
        [:a {:href (str "dcd" year ".html")} year])]]

    [:div.footer-legal
     [:a {:href "https://foundation.clojuredays.org/privacy.html"} "Privacy policy"]
     [:a {:href "https://foundation.clojuredays.org/terms.html"} "Terms and conditions"]]]])

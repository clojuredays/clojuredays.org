(ns dcd-website.agenda
  (:require [clojure.string :as string]))

(defn- speaker-slot? [{:keys [type profile-pic]}]
  (and profile-pic (#{:lightning :talk :placeholder} type)))

(defn- agenda-row [{:keys [title time author co-speaker type] :as slot}]
  (let [[start end] time
        kind        (or type (if author :talk :org))]
    ^{:key (str time author)}
    [:li {:class (str "slot slot-" (name kind))}
     [:span.time
      (when start [:span.start start])
      (when end [:span.end end])]
     [:div.what
      (if (speaker-slot? slot)
        [:a.slot-title {:href (str "#" title)} title]
        [:span.slot-title title])
      (when author
        [:span.who author
         (when-let [co-author (:author co-speaker)]
           (str " & " co-author))])]
     (case kind
       :talk      [:span.tag "Talk"]
       :lightning [:span.tag.tag-lightning "Lightning"]
       nil)]))

(defn recordings-component
  "A note linking to the YouTube playlist with all the recordings of an edition."
  [edition playlist-id]
  [:p.section-note.recordings
   "Missed a talk? "
   [:a {:href   (str "https://www.youtube.com/playlist?list=" playlist-id)
        :target :_blank}
    (str "Watch all the " edition " recordings on YouTube")] "."])

(defn agenda-component [agenda-data]
  [:ol.agenda
   (doall (->> agenda-data
               ;; rows without a time are group headings ("Lightning Talks"):
               ;; the per-slot tag already conveys that
               (filter :time)
               (map agenda-row)))])

(defn- strip-protocol [url]
  (string/replace url #"https?://" ""))

;; courtesy of clj-commons/humanize
(defn- max-20-chars [the-string]
  (let [suffix "…"
        suffix-len (count suffix)
        max-length 20
        string-len (count the-string)]
    (if (<= string-len max-length)
      the-string
      (str (subs the-string 0 (- max-length suffix-len)) suffix))))

(defn- x-handle
  "Normalises a speaker's X/Twitter handle: accepts `handle`, `@handle` or a
  full twitter.com/x.com profile URL. Returns nil when there is no handle."
  [twitter]
  (when (string? twitter)
    (let [handle (-> (string/trim twitter)
                     (string/replace #"^(?i)(https?://)?(www\.|mobile\.)?(twitter|x)\.com/" "")
                     (string/replace #"^@" "")
                     (string/replace #"[/?#].*$" ""))]
      (when-not (string/blank? handle)
        handle))))

(defn- speaker-name-block [{:keys [author type profile-pic twitter blog]} co-speaker?]
  [:div.speaker-name
   [:span.photo
    [:img (cond-> {:src (str "img/speakers/" profile-pic) :alt author :loading "lazy"}
            co-speaker? (assoc :class "co-speaker"))]]
   (when-not (= :placeholder type)
     [:h3 author])
   (when-let [handle (x-handle twitter)]
     [:a.twitter-link {:href (str "https://x.com/" handle) :target :_blank}
      [:span.twitter-handle [:img {:class "icon" :src "img/icons/x.svg"}] (str "@" handle)]])
   (when blog
     (let [link-url blog
           link-text (-> blog
                         strip-protocol
                         max-20-chars)]
       [:a.twitter-link {:href link-url}
        [:span.twitter-handle [:img {:class "icon" :src "img/icons/external-link.png"}] link-text]]))])

(defn speaker-component [{:keys [author description title type bio youtube-link co-speaker] :as speaker}]
  ^{:key author}
  [:div.speaker
   [:div.name
    (speaker-name-block speaker false)
    (when co-speaker
      (speaker-name-block co-speaker true))]
   [:div.info
    [:h3.title {:id title}
     (when (= :lightning type)
       [:span.lightning "lightning talk"])
     title]
    [:div.description description]
    (when bio
      (let [speaker-title (if co-speaker
                            "speakers"
                            "speaker")]
        [:div.bio "About the " speaker-title ": "
         (if co-speaker
           [:span
            [:p bio]
            [:p (:bio co-speaker)]]
           bio)]))
    (when youtube-link
      [:a.youtube-link {:href youtube-link
                        :target :_blank}
       "Watch on YouTube"])]])

(defn speakers-component [agenda-data]
  [:div.speakers
   (doall (->> agenda-data
               (filter speaker-slot?)
               (map speaker-component)))])

(ns frontend.components.onboarding
  (:require [frontend.context.i18n :refer [t]]
            [frontend.ui :as ui]
            [frontend.state :as state]))

(defn help
  []
  [:div.help.cp__sidebar-help-docs
   (let [discourse-with-icon [:div.flex-row.inline-flex.items-center
                              [:span.mr-1 (t :help/forum-community)]
                              (ui/icon "message-circle" {:style {:font-size 20}})]
         list
         [{:title (t :help/title-usage)
           :children [[[:a
                        {:on-click (fn [] (state/sidebar-add-block! (state/get-current-repo) "shortcut-settings" :shortcut-settings))}
                        [:div.flex-row.inline-flex.items-center
                         [:span.mr-1 (t :help/shortcuts)]
                         (ui/icon "command" {:style {:font-size 20}})]]]
                      [(t :help/docs) "https://patternautomation.io/memory-ai"]
                      [(t :help/start) "https://patternautomation.io/memory-ai"]
                      ["FAQ" "https://patternautomation.io/memory-ai"]]}

          {:title (t :help/title-community)
           :children [[(t :help/awesome-logseq) "https://patternautomation.io/memory-ai"]
                      [(t :help/blog) "https://patternautomation.io/memory-ai"]
                      [discourse-with-icon "https://patternautomation.io/memory-ai"]]}

          {:title (t :help/title-development)
           :children [[(t :help/roadmap) "https://patternautomation.io/memory-ai"]
                      [(t :help/bug) "https://patternautomation.io/memory-ai"]
                      [(t :help/feature) "https://patternautomation.io/memory-ai"]
                      [(t :help/changelog) "https://patternautomation.io/memory-ai"]]}

          {:title (t :help/title-about)
           :children [[(t :help/about) "https://patternautomation.io/memory-ai"]]}

          {:title (t :help/title-terms)
           :children [[(t :help/privacy) "https://patternautomation.io/memory-ai"]
                      [(t :help/terms) "https://patternautomation.io/memory-ai"]]}]]



     (map (fn [sublist]
            [[:p.mt-4.mb-1 [:b (:title sublist)]]
             [:ul
              (map (fn [[title href]]
                     [:li
                      (if href
                        [:a {:href href :target "_blank"} title]
                        title)])
                (:children sublist))]])
       list))])

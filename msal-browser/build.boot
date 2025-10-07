(set-env!
 :resource-paths #{"resources"}
 :dependencies '[[cljsjs/boot-cljsjs "0.10.5" :scope "test"]])

(require '[cljsjs.boot-cljsjs.packaging :refer :all])

(def +lib-version+ "4.24.1")
(def +version+ (str +lib-version+ "-m0"))

(task-options!
 pom  {:project     'io.github.cljsjs.cljsjs/msal-browser
       :version     +version+
       :description "Microsoft Authentication Library for JavaScript (MSAL.js) for Browser-Based Single-Page Applications"
       :url         "https://github.com/AzureAD/microsoft-authentication-library-for-js/tree/dev/lib/msal-browser"
       :license     {"MIT" "https://opensource.org/licenses/MIT"}
       :scm         {:url "https://github.com/cljsjs/packages"}})

(deftask package []
  (comp
   (download :url      (str "https://unpkg.com/@azure/msal-browser@" +lib-version+ "/lib/msal-browser.js")
             :target   "cljsjs/msal-browser/development/msal-browser.inc.js")
   (download :url      (str "https://unpkg.com/@azure/msal-browser@" +lib-version+ "/lib/msal-browser.min.js")
             :target   "cljsjs/msal-browser/production/msal-browser.min.inc.js")
   (deps-cljs :provides ["cljsjs.msal-browser" "msal-browser"])
   (pom)
   (jar)
   (validate)))

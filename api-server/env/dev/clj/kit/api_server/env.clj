(ns kit.api-server.env
  (:require
    [clojure.tools.logging :as log]
    [kit.api-server.dev-middleware :refer [wrap-dev]]))

(def defaults
  {:init       (fn []
                 (log/info "\n-=[api-server starting using the development or test profile]=-"))
   :start      (fn []
                 (log/info "\n-=[api-server started successfully using the development or test profile]=-"))
   :stop       (fn []
                 (log/info "\n-=[api-server has shut down successfully]=-"))
   :middleware wrap-dev
   :opts       {:profile       :dev}})

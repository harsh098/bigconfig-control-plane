(ns kit.api-server.env
  (:require [clojure.tools.logging :as log]))

(def defaults
  {:init       (fn []
                 (log/info "\n-=[api-server starting]=-"))
   :start      (fn []
                 (log/info "\n-=[api-server started successfully]=-"))
   :stop       (fn []
                 (log/info "\n-=[api-server has shut down successfully]=-"))
   :middleware (fn [handler _] handler)
   :opts       {:profile :prod}})

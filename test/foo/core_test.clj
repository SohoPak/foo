(ns foo.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [datomic.api :as d]))

(deftest a-test
  (testing "works in lein test, does not work in emacs cider "
    (let [db-name (str (gensym))
          uri (str "datomic:mem://" db-name)
          _ (d/create-database uri)
          conn (d/connect uri)
          schema [{:db/ident :foo/name
                   :db/valueType :db.type/string
                   :db/cardinality :db.cardinality/one}]
          _ (d/transact conn schema)
          data [{:db/id "foo"
                 :foo/name "foo"}]
          foo-eid  (get-in @(d/transact conn data) [:tempids "foo"])
          expected nil
          actual (d/entity (d/db conn) foo-eid)]
      (is (= expected actual)))))

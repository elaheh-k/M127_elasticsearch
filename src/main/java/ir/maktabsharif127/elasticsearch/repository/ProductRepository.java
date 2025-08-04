package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface ProductRepository extends BaseRepository<Product> {

    //native query AKA elastic DSL query
//    @Query("{\"match\": {\"name\": {\"query\": \"?0\"}}}")
    @Query("""
            {
                      "bool":{
                        "must":[
                          {
                            "term":{
                              "name": "#{#name}"
                            }
                          }
                        ]
                      }
                    }
            """)
    Page<Product> CustomfindByName(String name, Pageable pageable);


    @Query("""
            {
               "bool":{
                    "must":[
                      {
                        "terms":{
                          "name": #{#names}
                        }
                      }
                    ]
                  }
            }
            """)
    Page<Product> findByNameIn(Collection<String> names, Pageable pageable);

    @Query("""
              "filter": [
                { "term":  { "status": "published" }},
                { "range": { "price": { "gte": #{#price}}}}
              ]
            }
            """)
    Page<Product> findByPriceGreaterThan(Double price, Pageable pageable);

}

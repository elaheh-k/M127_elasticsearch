package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.Order;
import ir.maktabsharif127.elasticsearch.entities.Product;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends BaseRepository<Order> {

    List<Order> findByCustomerId(Long customerId);

    @Query("""
            {
              "query": {
                "nested": {
                  "path": "products",
                  "query": {
                    "match": {
                      "products.name": "?0"
                    }
                  }
                }
              }
            }
            """)
    List<Order> findByProducts_name(String productName);
}

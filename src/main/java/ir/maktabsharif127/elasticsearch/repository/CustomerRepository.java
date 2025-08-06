package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.Customer;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends UserRepository<Customer> {

    @Query("""
            {
            "wildcard": {
                  "firstName": "*#{#firstName}*"
                }
            }
            """)
    List<Customer> findByFirstName(String firstName);

}

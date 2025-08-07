package ir.maktabsharif127.elasticsearch.repository;


import ir.maktabsharif127.elasticsearch.entities.Customer;
import ir.maktabsharif127.elasticsearch.entities.User;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;

@NoRepositoryBean
public interface UserRepository<T extends User> extends BaseRepository<T> {

    Optional<T> findByUsernameAndPassword(String username, String password);
}

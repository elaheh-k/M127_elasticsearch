package ir.maktabsharif127.elasticsearch.service;

import ir.maktabsharif127.elasticsearch.entities.User;
import ir.maktabsharif127.elasticsearch.repository.UserRepository;

public abstract class UserServiceImpl<T extends User, R extends UserRepository<T>> extends BaseServiceImpl<T, R> implements UserService<T> {
    public UserServiceImpl(R repository) {
        super(repository);
    }

    @Override
    public T login(String username, String password) {
        return repository.findByUsernameAndPassword(username, password).orElseThrow(()->new RuntimeException("not found"));
    }
}

package ir.maktabsharif127.elasticsearch.service;

import ir.maktabsharif127.elasticsearch.entities.Customer;
import ir.maktabsharif127.elasticsearch.entities.User;

public interface UserService<T extends User> extends BaseService<T> {

    T login(String username, String password);

}

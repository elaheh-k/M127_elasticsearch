package ir.maktabsharif127.elasticsearch.service;

import ir.maktabsharif127.elasticsearch.entities.Customer;
import ir.maktabsharif127.elasticsearch.repository.CustomerRepository;

public class CustomerServiceImpl extends UserServiceImpl<Customer, CustomerRepository> implements CustomerService{
    public CustomerServiceImpl(CustomerRepository repository) {
        super(repository);
    }
}

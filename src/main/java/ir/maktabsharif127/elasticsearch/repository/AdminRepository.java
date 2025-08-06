package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.Admin;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends UserRepository<Admin> {
}

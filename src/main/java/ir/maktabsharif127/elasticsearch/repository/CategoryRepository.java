package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.Category;

import java.util.List;

public interface CategoryRepository {

    List<Category> findSubCategories(Long categoryId);
}

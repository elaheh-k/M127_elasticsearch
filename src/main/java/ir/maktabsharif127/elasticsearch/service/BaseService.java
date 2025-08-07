package ir.maktabsharif127.elasticsearch.service;

import ir.maktabsharif127.elasticsearch.entities.BaseDocument;

import java.util.List;

public interface BaseService<T extends BaseDocument> {

    T save(T t);

    void deleteById(Long id);

    T findById(Long id);

    List<T> findAll();
}

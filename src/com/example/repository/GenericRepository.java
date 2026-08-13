package com.example.repository;

 import java.util.List;

public interface GenericRepository<T, ID> {

    void save(T entity);

    T findById(ID id);

    List<T> findAll();

    void update(ID id, T entity);

    void delete(ID id);
}

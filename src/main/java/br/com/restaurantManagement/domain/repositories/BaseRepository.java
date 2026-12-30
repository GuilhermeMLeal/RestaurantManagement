package br.com.restaurantManagement.domain.repositories;

import java.util.List;
import java.util.Optional;

public interface BaseRepository<T, Id> {
    Optional<T> findById(Id id);

    List<T> findAll(int size, int offset);

    int save(T entity);

    int update(T entity);

    int delete(Id id);

    long count();
}
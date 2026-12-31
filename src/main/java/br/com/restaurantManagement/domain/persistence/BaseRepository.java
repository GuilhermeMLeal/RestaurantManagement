package br.com.restaurantManagement.domain.persistence;

import java.util.Optional;

public interface BaseRepository<T, ID> {
    Optional<T> findById(ID id);

    int save(T entity);

    int update(T entity);

    int delete(ID id);
}
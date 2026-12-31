package br.com.restaurantManagement.domain.persistence;

import java.util.List;

public interface PageableRepository<T> {
    List<T> findAll(int size, int offset);

    long count();
}
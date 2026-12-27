package br.com.restaurantManagement.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.restaurantManagement.entities.User;

public interface UserRepository {
    Optional<User> findById(UUID id);
    List<User> findAll(int size, int offset);
    Integer save(User person);
    Integer updater(User person);
    Integer delete(Long id);
}
package br.com.restaurantManagement.domain.persistence.user;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.persistence.BaseRepository;
import br.com.restaurantManagement.domain.persistence.PageableRepository;
import br.com.restaurantManagement.presentation.dtos.user.UserExistenceDTO;

public interface UserRepository extends BaseRepository<User, UUID>, PageableRepository<User> {
    List<User> findByName(String name, int size, int offset);

    Optional<User> findByEmail(String email);

    Optional<User> findByLogin(String login);

    UserExistenceDTO existsByEmail(String email);

    UserExistenceDTO existsByLogin(String login);

    long countByName(String name);

    int updatePassword(UUID id, String encodedPassword);
}
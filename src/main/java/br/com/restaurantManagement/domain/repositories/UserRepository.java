package br.com.restaurantManagement.domain.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.restaurantManagement.domain.entities.user.User;

public interface UserRepository extends BaseRepository<User, UUID> {
    List<User> findByName(String name);

    Optional<User> findByEmail(String email);

    Optional<User> findByLogin(String login);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, UUID id);

    boolean existsByLoginAndIdNot(String login, UUID id);

    int updatePassword(UUID id, String encodedPassword);
}
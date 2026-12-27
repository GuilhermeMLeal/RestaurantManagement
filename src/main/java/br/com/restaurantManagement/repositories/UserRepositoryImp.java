package br.com.restaurantManagement.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.restaurantManagement.entities.User;

@Repository
public class UserRepositoryImp implements UserRepository {

    private final JdbcClient jdbcClient;

    public UserRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<User> findById(Long id) {
        return this.jdbcClient.sql("SELECT * FROM person WHERE id = ?;")
                .param(1, id).query(User.class).optional();
    }

    @Override
    public List<User> findAll(int size, int offset) {
        return this.jdbcClient.sql("SELECT * FROM person LIMIT ? OFFSET ? ")
                .param(1, size).param(2, offset)
                .query(User.class).list();
    }

    @Override
    public Integer save(User user) {
        return this.jdbcClient.sql("INSERT INTO person (person_name, cpf, phone, email) VALUES (?,?,?,?);")
        .param(1, person.getPersonName())
        .param(2, person.getCpf())
        .param(3, person.getPhone())
        .param(4, person.getEmail()).update();
    }

    @Override
    public Integer updater(User user, Long id) {
        return this.jdbcClient.sql("UPDATE person SET person_name = ?, cpf = ?, phone = ?, email = ? WHERE id = ?;")
        .param(1, person.getPersonName())
        .param(2, person.getCpf())
        .param(3, person.getPhone())
        .param(4, person.getEmail())
        .param(5, id).update();
    }

    @Override
    public Integer delete(Long id) {
        return this.jdbcClient.sql("DELETE FROM person WHERE id = ?;")
                .param(1, id).update();
    }
}
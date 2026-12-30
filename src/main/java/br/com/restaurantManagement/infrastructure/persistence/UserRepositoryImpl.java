package br.com.restaurantManagement.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.repositories.UserRepository;
import br.com.restaurantManagement.presentation.dtos.user.UserExistenceDTO;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final JdbcClient jdbcClient;
    private final RowMapper<User> userRowMapper;

    private final String SELECT_USER = """
            SELECT
                BIN_TO_UUID(id) AS id,
                name,
                email,
                login,
                password,
                user_type,
                updated_at
            FROM users
            """;

    public UserRepositoryImpl(
            JdbcClient jdbcClient,
            RowMapper<User> userRowMapper) {

        this.jdbcClient = jdbcClient;
        this.userRowMapper = userRowMapper;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jdbcClient.sql(SELECT_USER + """
                WHERE id = UUID_TO_BIN(:id)
                """)
                .param("id", id.toString())
                .query(userRowMapper)
                .optional();
    }

    @Override
    public List<User> findAll(int size, int offset) {
        return jdbcClient.sql(SELECT_USER + """
                ORDER BY name, id
                LIMIT :size OFFSET :offset
                """)
                .param("size", size)
                .param("offset", offset)
                .query(userRowMapper)
                .list();
    }

    @Override
    public List<User> findByName(String name, int size, int offset) {
        return jdbcClient.sql(SELECT_USER + """
                WHERE name LIKE :name
                ORDER BY name, id
                LIMIT :size OFFSET :offset
                """)
                .param("name", "%" + name + "%")
                .param("size", size)
                .param("offset", offset)
                .query(userRowMapper)
                .list();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jdbcClient.sql(SELECT_USER + """
                WHERE email = :email
                """)
                .param("email", email)
                .query(userRowMapper)
                .optional();
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return jdbcClient.sql(SELECT_USER + """
                WHERE login = :login
                """)
                .param("login", login)
                .query(userRowMapper)
                .optional();
    }

    @Override
    public UserExistenceDTO existsByEmail(String email) {
        return jdbcClient.sql("""
                SELECT
                    1 AS found,
                    BIN_TO_UUID(id) AS id
                FROM users
                WHERE email = :email
                """)
                .param("email", email)
                .query((rs, rowNum) -> new UserExistenceDTO(
                        rs.getBoolean("found"),
                        UUID.fromString(rs.getString("id"))))
                .optional()
                .orElse(new UserExistenceDTO(false, null));
    }

    @Override
    public UserExistenceDTO existsByLogin(String login) {
        return jdbcClient.sql("""
                SELECT
                    1 AS found,
                    BIN_TO_UUID(id) AS id
                FROM users
                WHERE login = :login
                """)
                .param("login", login)
                .query((rs, rowNum) -> new UserExistenceDTO(
                        rs.getBoolean("found"),
                        UUID.fromString(rs.getString("id"))))
                .optional()
                .orElse(new UserExistenceDTO(false, null));
    }

    @Override
    public int save(User user) {
        return jdbcClient.sql("""
                INSERT INTO users (
                    id,
                    name,
                    email,
                    login,
                    password,
                    user_type
                )
                VALUES (
                    UUID_TO_BIN(:id),
                    :name,
                    :email,
                    :login,
                    :password,
                    :userType
                )
                """)
                .param("id", user.getId().toString())
                .param("name", user.getName())
                .param("email", user.getEmail())
                .param("login", user.getLogin())
                .param("password", user.getPassword())
                .param("userType", user.getRule().getCode())
                .update();
    }

    @Override
    public int update(User user) {
        return jdbcClient.sql("""
                UPDATE users
                SET name = :name,
                    email = :email,
                    login = :login
                WHERE id = UUID_TO_BIN(:id)
                """)
                .param("id", user.getId().toString())
                .param("name", user.getName())
                .param("email", user.getEmail())
                .param("login", user.getLogin())
                .update();
    }

    @Override
    public int updatePassword(UUID id, String encodedPassword) {
        return jdbcClient.sql("""
                UPDATE users
                SET password = :password
                WHERE id = UUID_TO_BIN(:id)
                """)
                .param("id", id.toString())
                .param("password", encodedPassword)
                .update();
    }

    @Override
    public int delete(UUID id) {
        return jdbcClient.sql("""
                DELETE FROM users
                WHERE id = UUID_TO_BIN(:id)
                """)
                .param("id", id.toString())
                .update();
    }

    @Override
    public long count() {
        return jdbcClient.sql("""
                SELECT COUNT(*)
                FROM users
                """)
                .query(Long.class)
                .single();
    }

    @Override
    public long countByName(String name) {
        return jdbcClient.sql("""
                SELECT COUNT(*)
                FROM users
                WHERE name LIKE :name
                """)
                .param("name", "%" + name + "%")
                .query(Long.class)
                .single();
    }
}
package br.com.restaurantManagement.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.restaurantManagement.domain.entities.user.Admin;
import br.com.restaurantManagement.domain.entities.user.Client;
import br.com.restaurantManagement.domain.entities.user.Owner;
import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.entities.user.UserRule;
import br.com.restaurantManagement.domain.repositories.UserRepository;

@Repository
public class UserRepositoryImp implements UserRepository {

    private final JdbcClient jdbcClient;

    private static final String SELECT_USER = """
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

    public UserRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private final RowMapper<User> userRowMapper = (rs, rowNum) -> {
        UUID id = UUID.fromString(rs.getString("id"));
        String name = rs.getString("name");
        String email = rs.getString("email");
        String login = rs.getString("login");
        String password = rs.getString("password");
        LocalDateTime updatedAt = rs.getTimestamp("updated_at").toLocalDateTime();
        UserRule rule = UserRule.fromCode(rs.getInt("user_type"));

        return switch (rule) {
            case ADMIN -> new Admin(id, name, email, login, password, null, updatedAt);
            case OWNER -> new Owner(id, name, email, login, password, null, updatedAt);
            case CLIENT -> new Client(id, name, email, login, password, null, updatedAt);
        };
    };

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
    public List<User> findByName(String name) {
        return jdbcClient.sql(SELECT_USER + """
                WHERE name LIKE :name
                ORDER BY name, id
                """)
                .param("name", "%" + name + "%")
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
    public boolean existsByEmail(String email) {
        return jdbcClient.sql("""
                SELECT 1
                FROM users
                WHERE email = :email
                LIMIT 1
                """)
                .param("email", email)
                .query(Integer.class)
                .optional()
                .isPresent();
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, UUID id) {
        return jdbcClient.sql("""
                SELECT 1
                FROM users
                WHERE email = :email
                  AND id <> UUID_TO_BIN(:id)
                LIMIT 1
                """)
                .param("email", email)
                .param("id", id.toString())
                .query(Integer.class)
                .optional()
                .isPresent();
    }

    @Override
    public boolean existsByLoginAndIdNot(String login, UUID id) {
        return jdbcClient.sql("""
                SELECT 1
                FROM users
                WHERE login = :login
                  AND id <> UUID_TO_BIN(:id)
                LIMIT 1
                """)
                .param("login", login)
                .param("id", id.toString())
                .query(Integer.class)
                .optional()
                .isPresent();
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
}
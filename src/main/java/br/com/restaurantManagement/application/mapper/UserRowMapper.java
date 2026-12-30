package br.com.restaurantManagement.application.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.entities.user.UserRule;
import br.com.restaurantManagement.domain.factory.UserFactory;

@Component
public class UserRowMapper implements RowMapper<User> {

    private final UserFactory userFactory;

    public UserRowMapper(UserFactory userFactory) {
        this.userFactory = userFactory;
    }

    @Override
    public User mapRow(ResultSet rs, int rowNum)
            throws SQLException {

        return userFactory.restore(
                UUID.fromString(rs.getString("id")),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("login"),
                rs.getString("password"),
                UserRule.fromCode(rs.getInt("user_type")),
                rs.getTimestamp("updated_at").toLocalDateTime());
    }
}
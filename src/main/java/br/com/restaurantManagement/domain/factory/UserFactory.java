package br.com.restaurantManagement.domain.factory;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import br.com.restaurantManagement.domain.entities.user.Admin;
import br.com.restaurantManagement.domain.entities.user.Client;
import br.com.restaurantManagement.domain.entities.user.Owner;
import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.entities.user.UserRule;

@Component
public class UserFactory {
    public User create(
            String name,
            String email,
            String login,
            String encodedPassword,
            UserRule rule) {

        return restore(
                UUID.randomUUID(),
                name,
                email,
                login,
                encodedPassword,
                rule,
                null);
    }

    public User restore(
            UUID id,
            String name,
            String email,
            String login,
            String encodedPassword,
            UserRule rule,
            LocalDateTime updatedAt) {

        return switch (rule) {
            case ADMIN -> new Admin(
                    id, name, email, login,
                    encodedPassword, null, updatedAt);

            case OWNER -> new Owner(
                    id, name, email, login,
                    encodedPassword, null, updatedAt);

            case CLIENT -> new Client(
                    id, name, email, login,
                    encodedPassword, null, updatedAt);
        };
    }
}
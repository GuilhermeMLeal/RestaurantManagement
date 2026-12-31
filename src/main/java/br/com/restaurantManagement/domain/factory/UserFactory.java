package br.com.restaurantManagement.domain.factory;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import br.com.restaurantManagement.domain.entities.address.Address;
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
            Address address,
            UserRule rule) {

        return restore(
                UUID.randomUUID(),
                name,
                email,
                login,
                encodedPassword,
                rule,
                address,
                null);
    }

    public User restore(
            UUID id,
            String name,
            String email,
            String login,
            String encodedPassword,
            UserRule rule,
            Address address,
            LocalDateTime updatedAt) {

        return switch (rule) {
            case ADMIN -> new Admin(
                    id, name, email, login,
                    encodedPassword, address, updatedAt);

            case OWNER -> new Owner(
                    id, name, email, login,
                    encodedPassword, address, updatedAt);

            case CLIENT -> new Client(
                    id, name, email, login,
                    encodedPassword, address, updatedAt);
        };
    }
}
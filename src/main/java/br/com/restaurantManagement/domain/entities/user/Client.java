package br.com.restaurantManagement.domain.entities.user;

import java.time.LocalDateTime;
import java.util.UUID;

import br.com.restaurantManagement.domain.entities.address.Address;

public class Client extends User {
    public Client() {
        super();
    }

    public Client(UUID id, String name, String email, String login, String password, Address address,
            LocalDateTime updatedAt) {
        super(id, name, email, login, password, address, updatedAt);
    }

    @Override
    public UserRule getRule() {
        return UserRule.CLIENT;
    }
}
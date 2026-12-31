package br.com.restaurantManagement.domain.entities.user;

import java.time.LocalDateTime;
import java.util.UUID;

import br.com.restaurantManagement.domain.entities.address.Address;

public abstract class User {
    private UUID id;
    private String name;
    private String email;
    private String login;
    private String password;
    private Address address;
    private LocalDateTime updatedAt;

    public abstract UserRule getRule();

    public User() {

    }

    public User(UUID id, String name, String email, String login, String password, Address address,
            LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.login = login;
        this.password = password;
        this.address = address;
        this.updatedAt = updatedAt;
    }

    public void updateProfile(String name, String email, String login, Address address) {
        this.name = name;
        this.email = email;
        this.login = login;
        this.address = address;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
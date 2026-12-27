package br.com.restaurantManagement.domain.entities.user;

public class Client extends User {
    @Override
    public UserRule getRule() {
        return UserRule.CLIENT;
    }
}
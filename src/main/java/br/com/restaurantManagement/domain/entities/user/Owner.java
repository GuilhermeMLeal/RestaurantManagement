package br.com.restaurantManagement.domain.entities.user;

public class Owner extends User {
    @Override
    public UserRule getRule() {
        return UserRule.OWNER;
    }
}
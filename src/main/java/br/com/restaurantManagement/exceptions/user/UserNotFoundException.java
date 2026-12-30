package br.com.restaurantManagement.exceptions.user;

import br.com.restaurantManagement.exceptions.base.ResourceNotFoundException;

public class UserNotFoundException extends ResourceNotFoundException {
    public UserNotFoundException() {
        super("User not found.");
    }
}
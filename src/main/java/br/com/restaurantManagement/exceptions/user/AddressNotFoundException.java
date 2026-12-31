package br.com.restaurantManagement.exceptions.user;

import br.com.restaurantManagement.exceptions.base.ResourceNotFoundException;

public class AddressNotFoundException extends ResourceNotFoundException {
    public AddressNotFoundException() {
        super("Address not found.");
    }
}
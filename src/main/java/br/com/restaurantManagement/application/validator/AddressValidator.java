package br.com.restaurantManagement.application.validator;

import org.springframework.stereotype.Component;

import br.com.restaurantManagement.domain.entities.address.Address;
import br.com.restaurantManagement.presentation.dtos.address.UpdateAddressDTO;

@Component
public class AddressValidator {
    public boolean hasChanges(Address address, UpdateAddressDTO updatedAddressDTO) {
        return !address.getStreet().equals(updatedAddressDTO.street())
                || !address.getNumber().equals(updatedAddressDTO.number())
                || !address.getCity().equals(updatedAddressDTO.city())
                || !address.getPostalCode().equals(updatedAddressDTO.postalCode());
    }
}
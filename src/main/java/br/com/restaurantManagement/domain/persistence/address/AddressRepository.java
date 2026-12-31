package br.com.restaurantManagement.domain.persistence.address;

import java.util.Optional;
import java.util.UUID;

import br.com.restaurantManagement.domain.entities.address.Address;
import br.com.restaurantManagement.domain.persistence.BaseRepository;

public interface AddressRepository extends BaseRepository<Address, Long> {
    Optional<Address> findByUserId(UUID userId);
}
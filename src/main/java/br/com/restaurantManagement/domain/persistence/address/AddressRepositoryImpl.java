package br.com.restaurantManagement.domain.persistence.address;

import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.restaurantManagement.domain.entities.address.Address;

@Repository
public class AddressRepositoryImpl implements AddressRepository {

    private final JdbcClient jdbcClient;

    private static final String SELECT_ADDRESS = """
            SELECT address.id, address.street, address.street_number AS number, 
            address.city, address.postal_code AS postalCode FROM addresses address 
            """;

    public AddressRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Address> findById(Long id) {
        return jdbcClient.sql(SELECT_ADDRESS + " WHERE address.id = :id;").param("id", id).query(Address.class)
                .optional();
    }

    @Override
    public Optional<Address> findByUserId(UUID userId) {
        return jdbcClient.sql(SELECT_ADDRESS
                + " INNER JOIN users user ON user.address_id = address.id WHERE user.id = UUID_TO_BIN(:userId);")
                .param("userId", userId.toString()).query(Address.class).optional();
    }

    @Override
    public int save(Address address) {
        return jdbcClient.sql("""
                INSERT INTO addresses (street, street_number, city, postal_code) 
                VALUES (:street, :number, :city, :postalCode)
                """)
                .param("street", address.getStreet()).param("number", address.getNumber())
                .param("city", address.getCity()).param("postalCode", address.getPostalCode()).update();
    }

    @Override
    public int update(Address address) {
        return jdbcClient.sql("""
                UPDATE addresses SET street = :street, street_number = :number, 
                city = :city,postal_code = :postalCode WHERE id = :id
                """)
                .param("id", address.getId()).param("street", address.getStreet())
                .param("number", address.getNumber()).param("city", address.getCity())
                .param("postalCode", address.getPostalCode()).update();
    }

    @Override
    public int delete(Long id) {
        return jdbcClient.sql(" DELETE FROM addresses WHERE id = :id;").param("id", id).update();
    }
}
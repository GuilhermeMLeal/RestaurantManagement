package br.com.restaurantManagement.domain.persistence.address;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import br.com.restaurantManagement.domain.entities.address.Address;
import br.com.restaurantManagement.presentation.dtos.address.SaveAddressDTO;

@Repository
public class AddressRepositoryImp implements AddressRepository {

    private final JdbcClient jdbcClient;

    public AddressRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Address> findById(Long id) {
        return jdbcClient.sql("""
                SELECT
                    id,
                    street,
                    street_number AS number,
                    city,
                    postal_code
                FROM addresses
                WHERE id = :id
                """)
                .param("id", id)
                .query(Address.class)
                .optional();
    }

    @Override
    public Optional<Address> findByUserId(UUID userId) {
        return jdbcClient.sql("""
                SELECT
                    id,
                    street,
                    street_number AS number,
                    city,
                    postal_code
                FROM addresses
                WHERE user_id = UUID_TO_BIN(:userId)
                """)
                .param("userId", userId.toString())
                .query(Address.class)
                .optional();
    }

    @Override
    public List<Address> findAll(int size, int offset) {
        return jdbcClient.sql("""
                SELECT
                    id,
                    street,
                    street_number AS number,
                    city,
                    postal_code
                FROM addresses
                LIMIT :size OFFSET :offset
                """)
                .param("size", size)
                .param("offset", offset)
                .query(Address.class)
                .list();
    }

    @Override
    public Integer save(UUID userId, SaveAddressDTO dto) {
        return jdbcClient.sql("""
                INSERT INTO addresses (
                    user_id,
                    street,
                    street_number,
                    city,
                    postal_code
                )
                VALUES (
                    UUID_TO_BIN(:userId),
                    :street,
                    :number,
                    :city,
                    :postalCode
                )
                """)
                .param("userId", userId.toString())
                .param("street", dto.street())
                .param("number", dto.number())
                .param("city", dto.city())
                .param("postalCode", dto.postalCode())
                .update();
    }

    @Override
    public Integer update(Long addressId, UUID userId, SaveAddressDTO dto) {
        return jdbcClient.sql("""
                UPDATE addresses SET
                    street = :street,
                    street_number = :number,
                    city = :city,
                    postal_code = :postalCode
                WHERE id = :addressId
                  AND user_id = UUID_TO_BIN(:userId)
                """)
                .param("street", dto.street())
                .param("number", dto.number())
                .param("city", dto.city())
                .param("postalCode", dto.postalCode())
                .param("addressId", addressId)
                .param("userId", userId.toString())
                .update();
    }

    @Override
    public Integer delete(Long id) {
        return jdbcClient.sql("DELETE FROM addresses WHERE id = :id;")
                .param("id", id)
                .update();
    }
}
package br.com.restaurantManagement.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Address {
    private Long id;
    private String street;
    private String number;
    private String city;
    private String postalCode;
}
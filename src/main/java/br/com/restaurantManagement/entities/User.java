package br.com.restaurantManagement.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class User {
    private UUID id;
    private UserRule userRule;
    private String name;
    private String email;
    private String login;
    private String password;
    private LocalDateTime lastDateTimeUpdate;
    private Address address;
}
package br.com.restaurantManagement.presentation.dtos.user;

import java.util.UUID;

public record UserExistenceDTO(boolean found, UUID id) {
}
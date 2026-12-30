package br.com.restaurantManagement.presentation.dtos.user;

import java.util.UUID;

import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.entities.user.UserRule;
import io.swagger.v3.oas.annotations.media.Schema;

public record LoginResponseDTO(
        @Schema(example = "550e8400-e29b-41d4-a716-446655440000") UUID id,
        @Schema(example = "João Dias") String name,
        @Schema(example = "joao.dias") String login,
        @Schema(example = "CLIENT") UserRule rule) {

    public static LoginResponseDTO fromEntity(User user) {
        return new LoginResponseDTO(user.getId(), user.getName(), user.getLogin(), user.getRule());
    }
}
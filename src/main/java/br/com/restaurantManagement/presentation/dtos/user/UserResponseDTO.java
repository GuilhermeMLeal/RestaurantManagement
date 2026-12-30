package br.com.restaurantManagement.presentation.dtos.user;

import java.time.LocalDateTime;
import java.util.UUID;

import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.entities.user.UserRule;
import io.swagger.v3.oas.annotations.media.Schema;

public record UserResponseDTO(
        @Schema(example = "550e8400-e29b-41d4-a716-446655440000") UUID id,
        @Schema(example = "João Dias") String name,
        @Schema(example = "joao@example.com") String email,
        @Schema(example = "joao.dias") String login,
        @Schema(example = "CLIENT") UserRule rule,
        @Schema(example = "2026-12-30T10:30:00") LocalDateTime updatedAt) {

    public static UserResponseDTO fromEntity(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getLogin(), user.getRule(),
                user.getUpdatedAt());
    }
}
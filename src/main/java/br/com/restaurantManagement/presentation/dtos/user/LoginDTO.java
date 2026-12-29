package br.com.restaurantManagement.presentation.dtos.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Record to be used in login authentication
public record LoginDTO(
                @NotBlank @Size(max = 50) @Schema(example = "joao.dias") String login,
                @NotBlank @Size(max = 72) @Schema(example = "Example2@26", accessMode = Schema.AccessMode.WRITE_ONLY) String password) {
}
package br.com.restaurantManagement.presentation.dtos.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Update user by the new password
public record UpdateUserPasswordDTO(
        @NotBlank @Size(max = 72) @Schema(example = "Example2@26", accessMode = Schema.AccessMode.WRITE_ONLY) String currentPassword,
        @NotBlank @Size(min = 8, max = 72) @Schema(example = "NewExample2@26", accessMode = Schema.AccessMode.WRITE_ONLY) String newPassword) {
}
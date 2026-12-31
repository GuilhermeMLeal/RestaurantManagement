package br.com.restaurantManagement.presentation.dtos.user;

import br.com.restaurantManagement.presentation.dtos.address.UpdateAddressDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Update user data without the password
public record UpdateUserWithoutPasswordDTO(
        @NotBlank @Size(max = 120) @Schema(example = "João Dias") String name,
        @NotBlank @Email @Size(max = 254) @Schema(example = "joao@example.com") String email,
        @NotBlank @Pattern(regexp = "[a-zA-Z0-9._-]{3,50}", message = "Use 3 to 50 letters, numbers, dots, _ or -") @Schema(example = "joao.dias") String login,
        @NotNull @Valid @Schema(description = "User's residential address") UpdateAddressDTO updateAddressDTO) {
}
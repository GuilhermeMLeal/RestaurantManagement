package br.com.restaurantManagement.presentation.dtos.user;

import br.com.restaurantManagement.domain.entities.user.UserRule;
import br.com.restaurantManagement.presentation.dtos.address.CreateAddressDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Record to be used in user register
public record CreateUserDTO(
        @NotBlank @Size(max = 120) @Schema(example = "João Dias") String name,
        @NotBlank @Email @Size(max = 254) @Schema(example = "joão@example.com") String email,
        @NotBlank @Pattern(regexp = "[a-zA-Z0-9._-]{3,50}", message = "Use 3 to 50 letters, numbers, dots, _ or -") @Schema(example = "joao.dias") String login,
        @NotBlank @Schema(requiredMode = Schema.RequiredMode.REQUIRED, minLength = 8, maxLength = 72, example = "Example2@26", accessMode = Schema.AccessMode.WRITE_ONLY) @Size(min = 8, max = 72) String password,
        @NotNull @Schema(example = "1") UserRule rule, @NotNull @Valid @Schema(description = "User's residential address") CreateAddressDTO createAddressDTO) {
}
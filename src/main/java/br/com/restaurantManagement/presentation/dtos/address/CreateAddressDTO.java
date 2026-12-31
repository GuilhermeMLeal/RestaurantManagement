package br.com.restaurantManagement.presentation.dtos.address;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateAddressDTO(
        @NotBlank @Size(max = 150) @Schema(example = "Rua das Flores") String street,
        @NotBlank @Size(max = 20) @Schema(example = "42 A") String number,
        @NotBlank @Size(max = 100) @Schema(example = "Curitiba") String city,
        @NotBlank @Pattern(regexp = "[0-9]{8}", message = "deve ter oito dígitos") @Schema(example = "80010000") String postalCode) {
}
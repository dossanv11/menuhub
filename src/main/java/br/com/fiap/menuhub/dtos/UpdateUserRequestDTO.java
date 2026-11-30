package br.com.fiap.menuhub.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRequestDTO(
        @NotBlank(message = "Field name is required")
        String name,
        @NotBlank(message = "Field email is required")
        String email,
        @NotBlank(message = "Field username is required")
        String username,
        @NotNull(message = "Field address is required")
        @Valid
        AddressRequestDTO address,
        @NotNull(message = "Field name is required")
        Integer userType
    ) {
}

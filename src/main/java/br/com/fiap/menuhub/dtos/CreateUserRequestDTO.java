package br.com.fiap.menuhub.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequestDTO(
        @NotBlank(message = "Field name is required")
        String name,
        @NotBlank(message = "Field email is required")
        String email,
        @NotBlank(message = "Field username is required")
        String username,
        @NotBlank(message = "Field password is required")
        String password,
        @NotNull(message = "Field address is required")
        @Valid
        AddressRequestDTO address,
        @NotNull(message = "Field usertype is required")
        Integer userType
){
}

package br.com.fiap.menuhub.dtos;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequestDTO(
        @NotBlank(message = "Field username is required")
        String username,
        @NotBlank(message = "Field currentPassword is required")
        String currentPassword,
        @NotBlank(message = "Field newPassword is required")
        String newPassword
    ) {
}

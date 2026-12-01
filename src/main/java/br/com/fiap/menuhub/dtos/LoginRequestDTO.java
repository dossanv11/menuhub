package br.com.fiap.menuhub.dtos;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @NotBlank(message = "Field username is required")
        String username,
        @NotBlank(message = "Field password is required")
        String password) {
}

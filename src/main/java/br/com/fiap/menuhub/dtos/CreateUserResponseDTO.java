package br.com.fiap.menuhub.dtos;

public record CreateUserResponseDTO(
        Long id,
        String name,
        String email,
        String username,
        Integer userType
) {
}

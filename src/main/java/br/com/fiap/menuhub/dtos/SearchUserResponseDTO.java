package br.com.fiap.menuhub.dtos;

import br.com.fiap.menuhub.entities.User;
import br.com.fiap.menuhub.enums.UserType;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.OffsetDateTime;

@JsonPropertyOrder({
        "id",
        "name",
        "email",
        "username",
        "lastUpdate",
        "address",
        "userType"
})
public record SearchUserResponseDTO(
        Long id,
        String name,
        String email,
        String username,
        OffsetDateTime lastUpdate,
        AddressResponseDTO address,
        UserType userType
) {
    public static SearchUserResponseDTO fromEntity(User user) {
        return new SearchUserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getUsername(),
                user.getLastUpdate(),
                AddressResponseDTO.fromEntity(user.getAddress()),
                user.getUserType()
        );
    }
}

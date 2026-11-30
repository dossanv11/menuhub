package br.com.fiap.menuhub.entities;

import br.com.fiap.menuhub.dtos.CreateUserRequestDTO;
import br.com.fiap.menuhub.dtos.UpdateUserRequestDTO;
import br.com.fiap.menuhub.enums.UserType;
import lombok.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class User {
    private Long id;
    private String name;
    private String email;
    private String username;
    private String password;
    private OffsetDateTime lastUpdate;
    private Address address;
    private UserType userType;

    public User(CreateUserRequestDTO createUserRequestDTO) {
        this.name = createUserRequestDTO.name();
        this.email = createUserRequestDTO.email();
        this.username = createUserRequestDTO.username();
        this.password = createUserRequestDTO.password();
        this.lastUpdate = OffsetDateTime.now();
        this.address = new Address(createUserRequestDTO.address());
        this.userType = UserType.fromCode(createUserRequestDTO.userType());
    }

    public User(UpdateUserRequestDTO  updateUserRequestDTO) {
        this.name = updateUserRequestDTO.name();
        this.email = updateUserRequestDTO.email();
        this.username = updateUserRequestDTO.username();
        this.lastUpdate = OffsetDateTime.now();
        this.address = new Address(updateUserRequestDTO.address());
        this.userType = UserType.fromCode(updateUserRequestDTO.userType());
    }
}

package br.com.fiap.menuhub.entities;

import br.com.fiap.menuhub.dtos.CreateUserRequestDTO;
import br.com.fiap.menuhub.enums.UserType;
import lombok.*;

import java.time.LocalDate;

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
    private LocalDate lastUpdate;
    private Address address;
    private UserType userType;

    public User(CreateUserRequestDTO createUserRequestDTO) {
        this.name = createUserRequestDTO.name();
        this.email = createUserRequestDTO.email();
        this.username = createUserRequestDTO.username();
        this.password = createUserRequestDTO.password();
        this.address = new Address(createUserRequestDTO.address());
        this.userType = UserType.fromCode(createUserRequestDTO.userType());
    }
}

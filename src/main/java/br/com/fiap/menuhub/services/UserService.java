package br.com.fiap.menuhub.services;

import br.com.fiap.menuhub.dtos.CreateUserRequestDTO;
import br.com.fiap.menuhub.dtos.CreateUserResponseDTO;
import br.com.fiap.menuhub.entities.User;
import br.com.fiap.menuhub.exceptions.DuplicatedDataException;
import br.com.fiap.menuhub.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public CreateUserResponseDTO saveUser(CreateUserRequestDTO createUserRequestDTO) {
        validateDuplicatedData(createUserRequestDTO);
        User userToSave = prepareDtoToEntity(createUserRequestDTO);
        User userSaved = this.userRepository.save(userToSave);
        Assert.notNull(userSaved.getId(), "User COULD NOT BE CREATED");

        return new CreateUserResponseDTO(
          userSaved.getId(),
          userSaved.getName(),
          userSaved.getEmail(),
          userSaved.getUsername(),
          userSaved.getUserType().getCode()
        );
    }

    private User prepareDtoToEntity(CreateUserRequestDTO createUserRequestDTO) {
        var userEntity =  new User(createUserRequestDTO);
        userEntity.setPassword(passwordEncoder.encode(createUserRequestDTO.password()));

        return userEntity;
    }

    private void validateDuplicatedData(CreateUserRequestDTO createUserRequestDTO) {
        Map<String, String> duplicities = new LinkedHashMap<>();

        if (userRepository.exists("email", createUserRequestDTO.email())) {
            duplicities.put("email", "The value provided for 'email' is already in use.");
        }

        if (userRepository.exists("username", createUserRequestDTO.username())) {
            duplicities.put("username", "The value provided for 'username' is already in use.");
        }

        if (!duplicities.isEmpty()) {
            throw new DuplicatedDataException("One or more unique fields are already in use.", duplicities);
        }
    }
}

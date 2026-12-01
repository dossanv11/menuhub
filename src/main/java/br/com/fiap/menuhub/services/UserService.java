package br.com.fiap.menuhub.services;

import br.com.fiap.menuhub.dtos.*;
import br.com.fiap.menuhub.entities.User;
import br.com.fiap.menuhub.exceptions.DuplicatedDataException;
import br.com.fiap.menuhub.exceptions.InvalidCredentialException;
import br.com.fiap.menuhub.exceptions.ResourceNotFoundException;
import br.com.fiap.menuhub.repositories.UserRepository;
import br.com.fiap.menuhub.repositories.projections.UserCredentials;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<SearchUserResponseDTO> findByName(String name) {
       return this.userRepository.findByName(name)
               .stream()
               .map(SearchUserResponseDTO::fromEntity)
               .toList();
    }

    public CreateUserResponseDTO saveUser(CreateUserRequestDTO createUserRequestDTO) {
        validateDuplicatedData(createUserRequestDTO.email(), createUserRequestDTO.username());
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

    public void updateUser(UpdateUserRequestDTO updateUserRequestDTO, Long id) {
        if (!userRepository.exists("id", id)) {
            throw new ResourceNotFoundException("User id not found");
        }
        validateDuplicatedData(updateUserRequestDTO.email(), updateUserRequestDTO.username());
        this.userRepository.update(new User(updateUserRequestDTO), id);
    }

    public void deleteUser(Long id) {
        if (!userRepository.exists("id", id)) {
            throw new ResourceNotFoundException("User id not found");
        }
        userRepository.delete(id);
    }

    public LoginResponseDTO validateLogin(LoginRequestDTO loginRequestDTO) {
        UserCredentials credentials = this.userRepository.findCredentialsByUsername(loginRequestDTO.username())
                .orElseThrow(() -> new InvalidCredentialException("Invalid username or password"));

        if (!this.passwordEncoder.matches(loginRequestDTO.password(), credentials.password())) {
            throw new InvalidCredentialException("Invalid username or password");
        }

        return new LoginResponseDTO("Authenticated successfully");
    }

    public void changePassword(ChangePasswordRequestDTO changePasswordRequestDTO) {
        UserCredentials credentials = this.userRepository.findCredentialsByUsername(changePasswordRequestDTO.username())
                .orElseThrow(() -> new InvalidCredentialException("Invalid username or password"));

        if (!this.passwordEncoder.matches(changePasswordRequestDTO.currentPassword(), credentials.password())) {
            throw new InvalidCredentialException("Invalid username or password");
        }

        String newEncodedPassword = this.passwordEncoder.encode(changePasswordRequestDTO.newPassword());
        int updatedRows = this.userRepository.updatePasswordByUsername(
                changePasswordRequestDTO.username(),
                newEncodedPassword,
                OffsetDateTime.now()
        );

        if (updatedRows == 0) {
            throw new InvalidCredentialException("Invalid username or password");
        }
    }

    private User prepareDtoToEntity(CreateUserRequestDTO createUserRequestDTO) {
        var userEntity =  new User(createUserRequestDTO);
        userEntity.setPassword(passwordEncoder.encode(createUserRequestDTO.password()));

        return userEntity;
    }

    private void validateDuplicatedData(String email, String username) {
        Map<String, String> duplicities = new LinkedHashMap<>();

        if (userRepository.exists("email", email)) {
            duplicities.put("email", "The value provided for 'email' is already in use.");
        }

        if (userRepository.exists("username", username)) {
            duplicities.put("username", "The value provided for 'username' is already in use.");
        }

        if (!duplicities.isEmpty()) {
            throw new DuplicatedDataException("One or more unique fields are already in use.", duplicities);
        }
    }
}

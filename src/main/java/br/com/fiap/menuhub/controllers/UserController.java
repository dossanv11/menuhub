package br.com.fiap.menuhub.controllers;

import br.com.fiap.menuhub.dtos.*;
import br.com.fiap.menuhub.services.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<SearchUserResponseDTO>> findByName(
            @RequestParam(name = "name") String name
    ) {
        var users = this.userService.findByName(name);
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<CreateUserResponseDTO> saveUser(
            @Valid @RequestBody CreateUserRequestDTO createUserRequestDTO
            ) {
        logger.info("Starting create user flow...");
        CreateUserResponseDTO response = this.userService.saveUser(createUserRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(
            @PathVariable("id") Long id,
            @Valid @RequestBody UpdateUserRequestDTO  updateUserRequestDTO
        ) {
        logger.info("Starting update user flow...");

        this.userService.updateUser(updateUserRequestDTO, id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id
    ) {
        logger.info("Starting delete user flow...");
        this.userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody @Valid LoginRequestDTO loginRequestDTO
    ) {
        LoginResponseDTO response = this.userService.validateLogin(loginRequestDTO);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/change-password")
    public ResponseEntity<Void> changePassword(
            @RequestBody @Valid ChangePasswordRequestDTO changePasswordRequestDTO
    ) {
        this.userService.changePassword(changePasswordRequestDTO);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

package br.com.fiap.menuhub.controllers;

import br.com.fiap.menuhub.dtos.CreateUserRequestDTO;
import br.com.fiap.menuhub.dtos.CreateUserResponseDTO;
import br.com.fiap.menuhub.services.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<CreateUserResponseDTO> saveUser(
            @Valid @RequestBody CreateUserRequestDTO createUserRequestDTO
            ) {
        logger.info("Starting create user flow...");
        CreateUserResponseDTO response = this.userService.saveUser(createUserRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

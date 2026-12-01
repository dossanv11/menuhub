package br.com.fiap.menuhub.controllers;

import br.com.fiap.menuhub.dtos.*;
import br.com.fiap.menuhub.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@Tag(name = "User", description = "Controller to handle user features as CRUD, authentication and update password")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
            description = "Search for all users with a full name or part of a name.",
            summary = "Search for users by name",
            responses = {
                    @ApiResponse(description = "Ok", responseCode = "200")
            }
    )
    @GetMapping("/search")
    public ResponseEntity<List<SearchUserResponseDTO>> findByName(
            @RequestParam(name = "name") String name
    ) {
        var users = this.userService.findByName(name);
        return ResponseEntity.ok(users);
    }

    @Operation(
            description = "Create user with all user datas. All datas are required and username/email are uniques.",
            summary = "Create users",
            responses = {
                    @ApiResponse(description = "Return in body: id, name, email, username and user type", responseCode = "201"),
                    @ApiResponse(description = "When some of username or email is/are already in use", responseCode = "409")
            }
    )
    @PostMapping
    public ResponseEntity<CreateUserResponseDTO> saveUser(
            @Valid @RequestBody CreateUserRequestDTO createUserRequestDTO
            ) {
        logger.info("Starting create user flow...");
        CreateUserResponseDTO response = this.userService.saveUser(createUserRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            description = "Update user with all user datas, except for password. For this, use another endpoint.",
            summary = "Update users",
            responses = {
                    @ApiResponse(description = "Ok", responseCode = "204"),
                    @ApiResponse(description = "When id is invalid or not found in DB", responseCode = "404"),
                    @ApiResponse(description = "When some of username or email is/are already in use", responseCode = "409")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(
            @PathVariable("id") Long id,
            @Valid @RequestBody UpdateUserRequestDTO  updateUserRequestDTO
        ) {
        logger.info("Starting update user flow...");

        this.userService.updateUser(updateUserRequestDTO, id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Operation(
            description = "Delete users by id.",
            summary = "Dele users",
            responses = {
                    @ApiResponse(description = "Ok", responseCode = "204"),
                    @ApiResponse(description = "When id is invalid or not found in DB", responseCode = "404")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id
    ) {
        logger.info("Starting delete user flow...");
        this.userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Operation(
            description = "Authenticate username and password",
            summary = "User Authentication",
            responses = {
                    @ApiResponse(description = "Return a massage informing aunthentication done well.", responseCode = "200"),
                    @ApiResponse(description = "When username/password is invalid", responseCode = "401")
            }
    )
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody @Valid LoginRequestDTO loginRequestDTO
    ) {
        LoginResponseDTO response = this.userService.validateLogin(loginRequestDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(
            description = "An exclusive endpoint to change password",
            summary = "Update passowrd",
            responses = {
                    @ApiResponse(description = "Ok", responseCode = "204"),
                    @ApiResponse(description = "When username/password is invalid", responseCode = "401")
            }
    )
    @PatchMapping("/change-password")
    public ResponseEntity<Void> changePassword(
            @RequestBody @Valid ChangePasswordRequestDTO changePasswordRequestDTO
    ) {
        this.userService.changePassword(changePasswordRequestDTO);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

package br.com.restaurantManagement.presentation.controller;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.restaurantManagement.application.interfaces.UserService;
import br.com.restaurantManagement.presentation.dtos.PageResponseDTO;
import br.com.restaurantManagement.presentation.dtos.user.CreateUserDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserWithoutPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "Endpoints for user management")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Create a new user", description = "Registers a new user in the system.")
    public ResponseEntity<UserResponseDTO> create(@Valid @RequestBody CreateUserDTO createUserDTO) {
        UserResponseDTO response = userService.create(createUserDTO);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find user by ID", description = "Returns a user based on the provided UUID.")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping
    @Operation(summary = "Find users", description = "Returns a paginated list of users with optional name filtering.")
    public ResponseEntity<PageResponseDTO<UserResponseDTO>> findAll(@RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        PageResponseDTO<UserResponseDTO> response = name == null ? userService.findAll(page, size)
                : userService.findByName(name, page, size);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Updates user information without changing the password.")
    public ResponseEntity<UserResponseDTO> update(@PathVariable UUID id,
            @Valid @RequestBody UpdateUserWithoutPasswordDTO updateUserWithoutPasswordDTO) {
        return ResponseEntity.ok(userService.update(id, updateUserWithoutPasswordDTO));
    }

    @PatchMapping("/{id}/password")
    @Operation(summary = "Update user password", description = "Changes the user password after validating the current password.")
    public ResponseEntity<Void> updatePassword(@PathVariable UUID id,
            @Valid @RequestBody UpdateUserPasswordDTO updateUserPasswordDTO) {
        userService.updatePassword(id, updateUserPasswordDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Deletes a user based on the provided UUID.")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
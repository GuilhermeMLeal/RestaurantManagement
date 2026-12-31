package br.com.restaurantManagement.application.validator;

import java.util.UUID;

import org.springframework.stereotype.Component;

import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.entities.user.UserRule;
import br.com.restaurantManagement.domain.persistence.user.UserRepository;
import br.com.restaurantManagement.exceptions.auth.ForbiddenOperationException;
import br.com.restaurantManagement.exceptions.base.BusinessValidationException;
import br.com.restaurantManagement.exceptions.base.ResourceConflictException;
import br.com.restaurantManagement.presentation.dtos.user.CreateUserDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserWithoutPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UserExistenceDTO;

@Component
public class UserValidator {
    private final UserRepository userRepository;
    private final AddressValidator addressValidator;

    public UserValidator(UserRepository userRepository, AddressValidator addressValidator) {
        this.userRepository = userRepository;
        this.addressValidator = addressValidator;
    }

    public void validateCreate(CreateUserDTO createUserDTO) {
        if (createUserDTO.rule() == UserRule.ADMIN) {
            throw new ForbiddenOperationException("Administrator registration is not allowed.");
        }
        validateEmail(createUserDTO.email(), null);
        validateLogin(createUserDTO.login(), null);
    }

    public void validateUpdate(User user, UpdateUserWithoutPasswordDTO dto) {
        boolean nameChanged = !user.getName().equals(dto.name());
        boolean emailChanged = !user.getEmail().equals(dto.email());
        boolean loginChanged = !user.getLogin().equals(dto.login());
        boolean addressChanged = addressValidator.hasChanges(user.getAddress(), dto.updateAddressDTO());

        if (!nameChanged && !emailChanged && !loginChanged && !addressChanged) {
            throw new BusinessValidationException("No changes were detected.");
        }

        if (emailChanged) {
            validateEmail(dto.email(), user.getId());
        }

        if (loginChanged) {
            validateLogin(dto.login(), user.getId());
        }
    }

    public void validateSearchName(String name) {
        if (name == null || name.isBlank()) {
            throw new BusinessValidationException("Name must be provided.");
        }
    }

    private void validateEmail(String email, UUID currentUserId) {
        UserExistenceDTO result = userRepository.existsByEmail(email);
        if (result.found() && !result.id().equals(currentUserId)) {
            throw new ResourceConflictException("Email already registered.");
        }
    }

    private void validateLogin(String login, UUID currentUserId) {
        UserExistenceDTO result = userRepository.existsByLogin(login);
        if (result.found() && !result.id().equals(currentUserId)) {
            throw new ResourceConflictException("Login already registered.");
        }
    }
}
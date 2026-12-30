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

    public UserValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void validateCreate(CreateUserDTO dto) {
        validateUserRule(dto.rule());
        validateEmail(dto.email(), null);
        validateLogin(dto.login(), null);
    }

    public void validateUpdate(User user, UpdateUserWithoutPasswordDTO updateUserWithoutPasswordDTO) {
        validateChanges(user, updateUserWithoutPasswordDTO);

        if (!user.getEmail().equals(updateUserWithoutPasswordDTO.email())) {
            validateEmail(updateUserWithoutPasswordDTO.email(), user.getId());
        }

        if (!user.getLogin().equals(updateUserWithoutPasswordDTO.login())) {
            validateLogin(updateUserWithoutPasswordDTO.login(), user.getId());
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

    private void validateChanges(User user, UpdateUserWithoutPasswordDTO updateUserWithoutPasswordDTO) {
        if (user.getName().equals(updateUserWithoutPasswordDTO.name())
                && user.getEmail().equals(updateUserWithoutPasswordDTO.email())
                && user.getLogin().equals(updateUserWithoutPasswordDTO.login())) {

            throw new BusinessValidationException("No changes were detected.");
        }
    }

    private void validateUserRule(UserRule rule) {
        if (rule == UserRule.ADMIN) {
            throw new ForbiddenOperationException("Administrator registration is not allowed.");
        }
    }
}
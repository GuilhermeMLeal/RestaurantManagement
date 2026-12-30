package br.com.restaurantManagement.application.validator;

import java.nio.charset.StandardCharsets;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import br.com.restaurantManagement.exceptions.auth.InvalidCredentialsException;
import br.com.restaurantManagement.exceptions.base.BusinessValidationException;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserPasswordDTO;

@Component
public class PasswordValidator {

    private static final int MAX_PASSWORD_BYTES = 72;

    private final PasswordEncoder passwordEncoder;

    public PasswordValidator(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public void validatePasswordChange(UpdateUserPasswordDTO dto, String encodedPassword) {
        validateCurrentPassword(dto.currentPassword(), encodedPassword);
        validateNewPassword(dto.currentPassword(), dto.newPassword());
    }

    public void validateCredentials(String password, String encodedPassword) {
        if (!isValidPasswordLength(password) || !passwordEncoder.matches(password, encodedPassword)) {
            throw new InvalidCredentialsException();
        }
    }

    public void validatePasswordLength(String password) {
        if (!isValidPasswordLength(password)) {
            throw new BusinessValidationException("Password must not exceed 72 bytes.");
        }
    }

    private void validateCurrentPassword(String currentPassword, String encodedPassword) {
        if (!isValidPasswordLength(currentPassword) || !passwordEncoder.matches(currentPassword, encodedPassword)) {
            throw new InvalidCredentialsException("Current password is incorrect.");
        }
    }

    private void validateNewPassword(String currentPassword, String newPassword) {
        validatePasswordLength(newPassword);
        if (currentPassword.equals(newPassword)) {
            throw new BusinessValidationException("The new password must be different from the current password.");
        }
    }

    private boolean isValidPasswordLength(String password) {
        return password != null && password.getBytes(StandardCharsets.UTF_8).length <= MAX_PASSWORD_BYTES;
    }
}
package br.com.restaurantManagement.application.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.restaurantManagement.application.interfaces.AuthService;
import br.com.restaurantManagement.application.validator.PasswordValidator;
import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.persistence.user.UserRepository;
import br.com.restaurantManagement.exceptions.auth.InvalidCredentialsException;
import br.com.restaurantManagement.presentation.dtos.user.LoginDTO;
import br.com.restaurantManagement.presentation.dtos.user.LoginResponseDTO;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordValidator passwordValidator;

    public AuthServiceImpl(UserRepository userRepository, PasswordValidator passwordValidator) {
        this.userRepository = userRepository;
        this.passwordValidator = passwordValidator;
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponseDTO login(LoginDTO dto) {
        User user = userRepository.findByLogin(dto.login())
                .orElseThrow(InvalidCredentialsException::new);
        passwordValidator.validateCredentials(dto.password(), user.getPassword());
        return LoginResponseDTO.fromEntity(user);
    }
}
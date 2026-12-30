package br.com.restaurantManagement.application.interfaces;

import br.com.restaurantManagement.presentation.dtos.user.LoginDTO;
import br.com.restaurantManagement.presentation.dtos.user.LoginResponseDTO;

public interface AuthService {
    LoginResponseDTO login(LoginDTO dto);
}
package br.com.restaurantManagement.application.interfaces;

import java.util.UUID;

import br.com.restaurantManagement.presentation.dtos.PageResponseDTO;
import br.com.restaurantManagement.presentation.dtos.user.CreateUserDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserWithoutPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UserResponseDTO;

public interface UserService {
    UserResponseDTO create(CreateUserDTO dto);

    PageResponseDTO<UserResponseDTO> findAll(int page, int size);

    PageResponseDTO<UserResponseDTO> findByName(String name, int page, int size);

    UserResponseDTO findById(UUID id);

    UserResponseDTO update(UUID id, UpdateUserWithoutPasswordDTO dto);

    void updatePassword(UUID id, UpdateUserPasswordDTO dto);

    void delete(UUID id);
}
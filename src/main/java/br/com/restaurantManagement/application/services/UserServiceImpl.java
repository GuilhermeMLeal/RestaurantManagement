package br.com.restaurantManagement.application.services;

import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.restaurantManagement.application.interfaces.UserService;
import br.com.restaurantManagement.application.utils.PaginationUtils;
import br.com.restaurantManagement.application.validator.PasswordValidator;
import br.com.restaurantManagement.application.validator.UserValidator;
import br.com.restaurantManagement.domain.entities.address.Address;
import br.com.restaurantManagement.domain.entities.user.User;
import br.com.restaurantManagement.domain.factory.UserFactory;
import br.com.restaurantManagement.domain.persistence.address.AddressRepository;
import br.com.restaurantManagement.domain.persistence.user.UserRepository;
import br.com.restaurantManagement.exceptions.base.ResourceNotFoundException;
import br.com.restaurantManagement.exceptions.user.AddressNotFoundException;
import br.com.restaurantManagement.exceptions.user.UserNotFoundException;
import br.com.restaurantManagement.presentation.dtos.PageResponseDTO;
import br.com.restaurantManagement.presentation.dtos.user.CreateUserDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UpdateUserWithoutPasswordDTO;
import br.com.restaurantManagement.presentation.dtos.user.UserResponseDTO;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserFactory userFactory;
    private final UserValidator userValidator;
    private final PasswordValidator passwordValidator;

    public UserServiceImpl(UserRepository userRepository, AddressRepository addressRepository,
            PasswordEncoder passwordEncoder, UserFactory userFactory,
            UserValidator userValidator, PasswordValidator passwordValidator) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.passwordEncoder = passwordEncoder;
        this.userFactory = userFactory;
        this.userValidator = userValidator;
        this.passwordValidator = passwordValidator;
    }

    @Override
    @Transactional
    public UserResponseDTO create(CreateUserDTO createUserDTO) {
        userValidator.validateCreate(createUserDTO);
        passwordValidator.validatePasswordLength(createUserDTO.password());
        Address address = new Address(createUserDTO.createAddressDTO().street(),
                createUserDTO.createAddressDTO().number(), createUserDTO.createAddressDTO().city(),
                createUserDTO.createAddressDTO().postalCode());
        User user = userFactory.create(createUserDTO.name(), createUserDTO.email(), createUserDTO.login(),
                passwordEncoder.encode(createUserDTO.password()), address, createUserDTO.rule());
        addressRepository.save(address);
        userRepository.save(user);
        return UserResponseDTO.fromEntity(user);
    }

    @Override
    public PageResponseDTO<UserResponseDTO> findAll(int page, int size) {
        int offset = PaginationUtils.calculateOffset(page, size);
        List<UserResponseDTO> users = userRepository.findAll(size, offset).stream().map(UserResponseDTO::fromEntity)
                .toList();

        return PageResponseDTO.of(users, page, size, userRepository.count());
    }

    @Override
    public PageResponseDTO<UserResponseDTO> findByName(String name, int page, int size) {
        userValidator.validateSearchName(name);

        int offset = PaginationUtils.calculateOffset(page, size);
        String searchName = name.strip();

        List<UserResponseDTO> users = userRepository.findByName(searchName, size, offset).stream()
                .map(UserResponseDTO::fromEntity).toList();

        return PageResponseDTO.of(users, page, size, userRepository.countByName(searchName));
    }

    @Override
    @Transactional
    public UserResponseDTO update(UUID id, UpdateUserWithoutPasswordDTO updateUserWithoutPasswordDTO) {
        User user = getUserById(id);
        Address address = addressRepository.findByUserId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found."));
        userValidator.validateUpdate(user, updateUserWithoutPasswordDTO);
        user.updateProfile(updateUserWithoutPasswordDTO.name(), updateUserWithoutPasswordDTO.email(),
                updateUserWithoutPasswordDTO.login(), address);

        if (userRepository.update(user) == 0) {
            throw new UserNotFoundException();
        }
        if (addressRepository.update(address) == 0) {
            throw new AddressNotFoundException();
        }
        return UserResponseDTO.fromEntity(user);
    }

    @Override
    @Transactional
    public void updatePassword(UUID id, UpdateUserPasswordDTO updateUserPasswordDTO) {
        User user = getUserById(id);
        passwordValidator.validatePasswordChange(updateUserPasswordDTO, user.getPassword());

        if (userRepository.updatePassword(id, passwordEncoder.encode(updateUserPasswordDTO.newPassword())) == 0) {
            throw new UserNotFoundException();
        }
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (userRepository.delete(id) == 0) {
            throw new UserNotFoundException();
        }
    }

    @Override
    public UserResponseDTO findById(UUID id) {
        return UserResponseDTO.fromEntity(getUserById(id));
    }

    private User getUserById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);
    }
}
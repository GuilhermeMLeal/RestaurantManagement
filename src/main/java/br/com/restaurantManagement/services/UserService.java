package br.com.restaurantManagement.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import br.com.restaurantManagement.entities.User;
import br.com.restaurantManagement.repositories.UserRepository;

@Service
public class UserService {
    // Let's focus on the contract rather than getting tied to a specific
    // implementation
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAllUsers(int page, int size) {
        int offset = (page - 1) * size; // -1 because the page intialize in 0
        return this.userRepository.findAll(size, offset);
    }

    public Optional<User> findUserById(Long id) {
        return this.userRepository.findById(id);
    }

    public void savePerson(User user) {
        var saved = this.userRepository.save(user);
        Assert.state(saved == 1, "Error to save the person " + user.getCpf());
    }

    public void updatePerson (User user, Long id){
        var updated = this.userRepository.updater(user, id);
        if(updated == 0){
            throw new RuntimeException("Person wasn't updated and not found!");
        }
    }

    public void deleteUser (Long id){
        var deleted = this.userRepository.delete(id);
        if(deleted == 0){
            throw new RuntimeException("Person wasn't deleted and not found!");
        }
    }
}
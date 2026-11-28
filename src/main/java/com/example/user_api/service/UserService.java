package com.example.user_api.service;

import org.springframework.stereotype.Service;

import com.example.user_api.repository.UserRepository;
import com.example.user_api.model.User;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }
    @Transactional 
    public boolean updateUserById(int id, User updatedUser) {
        if (!userRepository.existsById(id)) {
            return false;
        }

        User user = new User(id, updatedUser.getName(), updatedUser.getEmail());
        userRepository.save(user);

        return true;
    }

    public boolean deleteById(int id) {
        if (!userRepository.existsById(id)) {
            return false;
        }

        userRepository.deleteById(id);
        return true;
    }

    public List<User> getUsersByName(String name) {
    return userRepository.findByName(name);
}
}
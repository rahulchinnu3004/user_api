package com.example.user_api.controller;
import com.example.user_api.service.*;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.user_api.dto.UserDTO;
import com.example.user_api.model.User;


import java.util.List;
@RestController
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

@GetMapping("/api/users")
public List<UserDTO> getUsers() {

    List<User> users = userService.getUsers();

    return users.stream()
            .map(user -> new UserDTO(user.getName(), user.getEmail()))
            .toList();
}

   @PostMapping("/api/users")
public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDTO){

    User user = new User(null, userDTO.getName(), userDTO.getEmail());

    User savedUser = userService.saveUser(user);

    UserDTO responseDTO = new UserDTO(
            savedUser.getName(),
            savedUser.getEmail()
    );

    return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
}

@GetMapping("/api/users/{id}")
public ResponseEntity<UserDTO> getUserById(@PathVariable int id) {

    User user = userService.getUserById(id);

    if (user == null) {
        return ResponseEntity.notFound().build();
    }

    UserDTO userDTO = new UserDTO(user.getName(), user.getEmail());

    return ResponseEntity.ok(userDTO);
}

    @PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUserById(@PathVariable int id, @RequestBody User updatedUser) {
        boolean status = userService.updateUserById(id, updatedUser);
        if (status) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping ("/api/users/{id}")
    public ResponseEntity<User> deleteUserById(@PathVariable int id) {
        boolean status = userService.deleteById(id);
        if (status) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/api/users/search")
public List<User> searchUsersByName(@RequestParam String name) {
    return userService.getUsersByName(name);
}
}
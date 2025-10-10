package com.app.pure_water.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.pure_water.repository.UserRepository;
import com.app.pure_water.service.UserService;
import com.app.pure_water.model.User;
import java.util.Optional;


@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;
    private final UserService userService;


    public UserController( UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }
    @GetMapping("/by-google-id")
    public ResponseEntity<User> getUserByGoogleId(@RequestParam String googleId) {
     User user = userService.findUserByGoogleId(googleId);
     return ResponseEntity.ok(user);
}

    
}

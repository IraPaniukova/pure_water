package com.app.pure_water.service;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.app.pure_water.model.User;
import com.app.pure_water.repository.UserRepository;

@Service
public class UserService {
     private final UserRepository userRepository;

    public UserService( UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User findUserByGoogleId(String googleId) {
    try {
        return userRepository.findByGoogleId(googleId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    } catch (DataAccessException e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Database error", e);
    }
}

}

package com.app.pure_water.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.pure_water.model.User;

public interface UserRepository extends JpaRepository<User, Integer> { 
     Optional<User> findByGoogleId(String googleId); // Custom query method
}

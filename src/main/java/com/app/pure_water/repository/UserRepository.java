package com.app.pure_water.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.app.pure_water.model.User;

public interface UserRepository extends JpaRepository<User, Integer> { }

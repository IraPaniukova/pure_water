package com.app.pure_water.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.pure_water.model.Water;

public interface WaterRepository extends JpaRepository<Water, Integer> {
    Optional <Water> findByUserIdAndDate(int userId, java.time.LocalDate date); // Custom query method
 }


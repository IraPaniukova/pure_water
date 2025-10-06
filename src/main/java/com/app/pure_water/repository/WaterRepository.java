package com.app.pure_water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.pure_water.model.Water;

public interface WaterRepository extends JpaRepository<Water, Integer> { }


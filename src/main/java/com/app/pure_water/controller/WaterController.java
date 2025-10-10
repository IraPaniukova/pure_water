package com.app.pure_water.controller;

import com.app.pure_water.model.User;
import com.app.pure_water.model.Water;
import com.app.pure_water.model.WaterDto;
import com.app.pure_water.repository.UserRepository;
import com.app.pure_water.repository.WaterRepository;
import com.app.pure_water.service.UserService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/water")
public class WaterController {

    private final WaterRepository waterRepository;
    private final UserRepository userRepository;
    private final UserService userService;  //final means the field cannot be reassigned after initialization

    public WaterController(WaterRepository waterRepository, UserRepository userRepository, UserService userService) {
        this.waterRepository = waterRepository;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    private WaterDto toWaterDto(Water water) {
        return new WaterDto(
                water.getId(),
                water.getUserId(),
                water.getDate(),
                water.getAmountMl()
        );
    }

    @PostMapping
    public ResponseEntity<?> postWater(@RequestParam int ml,
                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                   @RequestParam String googleId) {
    if (date.isAfter(LocalDate.now())) {
        return ResponseEntity.badRequest().body("Date cannot be in the future");
    }

    try {
        User user = userService.findUserByGoogleId(googleId);
        // if i was not reusing the function, i could just wrote following, where Optional checks if the value exists :
        // Optional<User> userOpt = userRepository.findByGoogleId(googleId);
        // if (userOpt.isEmpty()) {
        //     return ResponseEntity.status(401).build();
        // }
        // User user = userOpt.get();

        Optional<Water> waterOpt = waterRepository.findByUserIdAndDate(user.getId(), date);
        Water water;
        if (waterOpt.isPresent()) {
            water = waterOpt.get(); // get the existing record because I cannot use get or set on an Optional object
            int newAmount = water.getAmountMl() + ml;
            if (newAmount < 0)
                return ResponseEntity.badRequest().body("The total amount of water cannot be negative: " + newAmount);
            if (newAmount > 10000)
                return ResponseEntity.badRequest().body("Cannot exceed 10 litres per day");
            water.setAmountMl(newAmount);
        } else {
            if (ml < 0)
                return ResponseEntity.badRequest().body("The amount of water cannot be negative.");
            water = new Water();
            water.setUserId(user.getId());
            water.setDate(date);
            water.setAmountMl(ml);
        }
        waterRepository.save(water);
        return ResponseEntity.ok(toWaterDto(water));

    } catch (Exception e) {
        // optional: log the error
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}


    // @GetMapping("/day")
    // public ResponseEntity<WaterDto> getWaterByDay(@RequestParam LocalDate date,
    //                                               @RequestParam String googleId) {

    //     if (date.isAfter(LocalDate.now()) || date.isBefore(LocalDate.now().minusDays(90))) {
    //         return ResponseEntity.badRequest().build();
    //     }

    //     Optional<User> userOpt = userRepository.findByGoogleId(googleId);
    //     if (userOpt.isEmpty()) {
    //         return ResponseEntity.status(401).build();
    //     }
    //     int userId = userOpt.get().getId();

    //     Optional<Water> waterOpt = waterRepository.findByUserIdAndDate(userId, date);
    //     if (waterOpt.isEmpty()) return ResponseEntity.notFound().build();

    //     return ResponseEntity.ok(toWaterDto(waterOpt.get()));
    // }

    // @GetMapping
    // public ResponseEntity<List<Water>> getAllWater() {
    //     return ResponseEntity.ok(waterRepository.findAll());
    // }

    // @GetMapping("/{id}")
    // public ResponseEntity<Water> getWaterById(@PathVariable int id) {
    //     Optional<Water> waterOpt = waterRepository.findById(id);
    //     return waterOpt.map(ResponseEntity::ok)
    //                    .orElseGet(() -> ResponseEntity.notFound().build());
    // }

    // private boolean waterExists(int id) {
    //     return waterRepository.existsById(id);
    // }
}

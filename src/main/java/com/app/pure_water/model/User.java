package com.app.pure_water.model;

import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;
 

@Entity
@Table(name = "Users")  // SQL table name
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id ;
    @Column(nullable = false)
    private String GoogleId ; 
    private String Name ;
    private String Email ;
    private Boolean IsDeleted ;  //Using soft delete
    private Integer DailyNormMl ;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Water> water = new ArrayList<>();    

    // getters and setters
    public int getId() { return Id; }
    public void setId(int id) { Id = id; }
    public String getGoogleId() { return GoogleId; }
    public void setGoogleId(String googleId) { GoogleId = googleId; }
    public String getName() { return Name; }
    public void setName(String name) { Name = name; }
    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }
    public Boolean getIsDeleted() { return IsDeleted; }
    public void setIsDeleted(Boolean isDeleted) { IsDeleted = isDeleted; }
    public Integer getDailyNormMl() { return DailyNormMl; }
    public void setDailyNormMl(Integer dailyNormMl) { DailyNormMl = dailyNormMl; }
    public List<Water> getWater() { return water; } 
    public void setWater(List<Water> water) { this.water = water; }
}

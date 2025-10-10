package com.app.pure_water.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "Water")  // SQL table name
public class Water {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private int UserId;
    private LocalDate Date;
    private Integer AmountMl; //Integer allows null values

    @ManyToOne
    @JoinColumn(name = "UserId", nullable = false)
    private User user;
    
    // getters and setters
    public int getId() { return Id; }       
    public void setId(int id) { Id = id; }
    public int getUserId() {  return UserId; }
    public void setUserId(int userId) { UserId = userId; }
    public LocalDate getDate() { return Date; }
    public void setDate(LocalDate date) { Date = date; }
    public Integer getAmountMl() { return AmountMl; }
    public void setAmountMl(Integer amountMl) { AmountMl = amountMl; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
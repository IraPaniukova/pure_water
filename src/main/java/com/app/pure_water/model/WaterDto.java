package com.app.pure_water.model;

import java.time.LocalDate;

public class WaterDto {
    private int Id;
    private int UserId;
    private LocalDate Date;
    private Integer AmountMl; //Integer allows null values

    
    public WaterDto(int id, int userId, LocalDate date, Integer amountMl) {
    this.Id = id;
    this.UserId = userId;
    this.Date = date;
    this.AmountMl = amountMl;
}

    // getters 
    public int getId() { return Id; }       
    public int getUserId() {  return UserId; }
    public LocalDate getDate() { return Date; }
    public Integer getAmountMl() { return AmountMl; }    
}

package com.vv.app.model;

import jakarta.persistence.*;

@Entity
@Table(name = "maid_settings")
public class MaidSettings {

    @Id
    private Long id = 1L;

    @Column(name = "daily_wage", nullable = false)
    private double dailyWage = 150.0;

    @Column(name = "off_days")
    private String offDays = "0"; // comma-separated day indices e.g. "0" = Sunday

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getDailyWage() { return dailyWage; }
    public void setDailyWage(double dailyWage) { this.dailyWage = dailyWage; }
    public String getOffDays() { return offDays; }
    public void setOffDays(String offDays) { this.offDays = offDays; }
}

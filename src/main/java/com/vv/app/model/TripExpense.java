package com.vv.app.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="trip_expenses")
public class TripExpense {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="trip_id") private Long tripId;
    @Column(name="day_number") private Integer dayNumber;
    private String person, description, category;
    @Column(name="amount_vnd") private BigDecimal amountVnd;
    @Column(name="amount_inr") private BigDecimal amountInr;
    @Column(name="exchange_rate") private BigDecimal exchangeRate;
    private LocalDate date;
    @Column(name="created_at") private LocalDateTime createdAt;
    public TripExpense(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getTripId(){return tripId;} public void setTripId(Long t){this.tripId=t;}
    public Integer getDayNumber(){return dayNumber;} public void setDayNumber(Integer d){this.dayNumber=d;}
    public String getPerson(){return person;} public void setPerson(String s){this.person=s;}
    public String getDescription(){return description;} public void setDescription(String s){this.description=s;}
    public String getCategory(){return category;} public void setCategory(String s){this.category=s;}
    public BigDecimal getAmountVnd(){return amountVnd;} public void setAmountVnd(BigDecimal b){this.amountVnd=b;}
    public BigDecimal getAmountInr(){return amountInr;} public void setAmountInr(BigDecimal b){this.amountInr=b;}
    public BigDecimal getExchangeRate(){return exchangeRate;} public void setExchangeRate(BigDecimal b){this.exchangeRate=b;}
    public LocalDate getDate(){return date;} public void setDate(LocalDate d){this.date=d;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
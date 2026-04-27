package com.vv.app.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="trip_days")
public class TripDay {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="trip_id") private Long tripId;
    @Column(name="day_number") private Integer dayNumber;
    private String title, city;
    @Column(columnDefinition="TEXT") private String description;
    private String meals, hotel;
    @Column(name="created_at") private LocalDateTime createdAt;
    public TripDay(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getTripId(){return tripId;} public void setTripId(Long t){this.tripId=t;}
    public Integer getDayNumber(){return dayNumber;} public void setDayNumber(Integer d){this.dayNumber=d;}
    public String getTitle(){return title;} public void setTitle(String s){this.title=s;}
    public String getCity(){return city;} public void setCity(String s){this.city=s;}
    public String getDescription(){return description;} public void setDescription(String s){this.description=s;}
    public String getMeals(){return meals;} public void setMeals(String s){this.meals=s;}
    public String getHotel(){return hotel;} public void setHotel(String s){this.hotel=s;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
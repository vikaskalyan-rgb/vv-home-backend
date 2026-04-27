package com.vv.app.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="trip_activities")
public class TripActivity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="trip_day_id") private Long tripDayId;
    @Column(name="trip_id") private Long tripId;
    private String title;
    @Column(columnDefinition="TEXT") private String description;
    @Column(name="time_slot") private String timeSlot;
    private String type;
    private boolean completed=false;
    @Column(name="created_at") private LocalDateTime createdAt;
    public TripActivity(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getTripDayId(){return tripDayId;} public void setTripDayId(Long t){this.tripDayId=t;}
    public Long getTripId(){return tripId;} public void setTripId(Long t){this.tripId=t;}
    public String getTitle(){return title;} public void setTitle(String s){this.title=s;}
    public String getDescription(){return description;} public void setDescription(String s){this.description=s;}
    public String getTimeSlot(){return timeSlot;} public void setTimeSlot(String s){this.timeSlot=s;}
    public String getType(){return type;} public void setType(String s){this.type=s;}
    public boolean isCompleted(){return completed;} public void setCompleted(boolean b){this.completed=b;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
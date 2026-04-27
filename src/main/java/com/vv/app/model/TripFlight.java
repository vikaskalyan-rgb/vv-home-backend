package com.vv.app.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="trip_flights")
public class TripFlight {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="trip_id") private Long tripId;
    private String leg;
    @Column(name="flight_number") private String flightNumber;
    @Column(name="from_city") private String fromCity;
    @Column(name="to_city") private String toCity;
    @Column(name="departure_time") private String departureTime;
    @Column(name="arrival_time") private String arrivalTime;
    private boolean booked=false;
    @Column(columnDefinition="TEXT") private String notes;
    @Column(name="created_at") private LocalDateTime createdAt;
    public TripFlight(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getTripId(){return tripId;} public void setTripId(Long t){this.tripId=t;}
    public String getLeg(){return leg;} public void setLeg(String s){this.leg=s;}
    public String getFlightNumber(){return flightNumber;} public void setFlightNumber(String s){this.flightNumber=s;}
    public String getFromCity(){return fromCity;} public void setFromCity(String s){this.fromCity=s;}
    public String getToCity(){return toCity;} public void setToCity(String s){this.toCity=s;}
    public String getDepartureTime(){return departureTime;} public void setDepartureTime(String s){this.departureTime=s;}
    public String getArrivalTime(){return arrivalTime;} public void setArrivalTime(String s){this.arrivalTime=s;}
    public boolean isBooked(){return booked;} public void setBooked(boolean b){this.booked=b;}
    public String getNotes(){return notes;} public void setNotes(String s){this.notes=s;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
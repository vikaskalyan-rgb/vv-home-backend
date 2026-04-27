package com.vv.app.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="trip_packing")
public class TripPacking {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="trip_id") private Long tripId;
    private String item, category;
    private boolean packed=false;
    @Column(name="created_at") private LocalDateTime createdAt;
    public TripPacking(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getTripId(){return tripId;} public void setTripId(Long t){this.tripId=t;}
    public String getItem(){return item;} public void setItem(String s){this.item=s;}
    public String getCategory(){return category;} public void setCategory(String s){this.category=s;}
    public boolean isPacked(){return packed;} public void setPacked(boolean b){this.packed=b;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
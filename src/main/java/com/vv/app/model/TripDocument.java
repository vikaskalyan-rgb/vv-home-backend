package com.vv.app.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="trip_documents")
public class TripDocument {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="trip_id") private Long tripId;
    private String title, type;
    @Column(columnDefinition="TEXT") private String content;
    @Column(name="created_at") private LocalDateTime createdAt;
    public TripDocument(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getTripId(){return tripId;} public void setTripId(Long t){this.tripId=t;}
    public String getTitle(){return title;} public void setTitle(String s){this.title=s;}
    public String getType(){return type;} public void setType(String s){this.type=s;}
    public String getContent(){return content;} public void setContent(String s){this.content=s;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
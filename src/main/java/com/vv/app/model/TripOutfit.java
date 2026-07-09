package com.vv.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trip_outfits")
public class TripOutfit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trip_id", nullable = false)
    private Long tripId;

    @Column(nullable = false, length = 50)
    private String person; // "Vikas" or "Varsha"

    @Column(name = "day_number", nullable = false)
    private int dayNumber;

    @Column(nullable = false, length = 20)
    private String section; // "inside" or "outside"

    @Column(nullable = false, columnDefinition = "TEXT")
    private String outfit;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getTripId() { return tripId; }
    public void setTripId(Long tripId) { this.tripId = tripId; }
    public String getPerson() { return person; }
    public void setPerson(String person) { this.person = person; }
    public int getDayNumber() { return dayNumber; }
    public void setDayNumber(int dayNumber) { this.dayNumber = dayNumber; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public String getOutfit() { return outfit; }
    public void setOutfit(String outfit) { this.outfit = outfit; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
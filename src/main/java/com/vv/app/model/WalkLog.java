package com.vv.app.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "walk_logs")
public class WalkLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private LocalDate date;

    @Column(nullable = false)
    private boolean walked = false;

    @Column
    private int duration = 30; // minutes

    @Column(length = 500)
    private String notes;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public boolean isWalked() { return walked; }
    public void setWalked(boolean walked) { this.walked = walked; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
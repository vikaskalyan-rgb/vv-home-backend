package com.vv.app.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "garden_logs")
public class GardenLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private LocalDate date;

    @Column(nullable = false)
    private boolean morning = false;

    @Column(nullable = false)
    private boolean evening = false;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public boolean isMorning() { return morning; }
    public void setMorning(boolean morning) { this.morning = morning; }
    public boolean isEvening() { return evening; }
    public void setEvening(boolean evening) { this.evening = evening; }
}
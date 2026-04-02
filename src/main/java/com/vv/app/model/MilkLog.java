package com.vv.app.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "milk_logs")
public class MilkLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private LocalDate date;

    @Column(nullable = false)
    private boolean delivered;

    @Column(nullable = false)
    private int packets = 2;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public boolean isDelivered() { return delivered; }
    public void setDelivered(boolean delivered) { this.delivered = delivered; }
    public int getPackets() { return packets; }
    public void setPackets(int packets) { this.packets = packets; }
}

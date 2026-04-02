package com.vv.app.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "milk_settings")
public class MilkSettings {

    @Id
    private Long id = 1L; // singleton row

    @Column(name = "price_per_packet", nullable = false, precision = 6, scale = 2)
    private BigDecimal pricePerPacket = new BigDecimal("24.00");

    @Column(name = "default_packets", nullable = false)
    private int defaultPackets = 2;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BigDecimal getPricePerPacket() { return pricePerPacket; }
    public void setPricePerPacket(BigDecimal pricePerPacket) { this.pricePerPacket = pricePerPacket; }
    public int getDefaultPackets() { return defaultPackets; }
    public void setDefaultPackets(int defaultPackets) { this.defaultPackets = defaultPackets; }
}

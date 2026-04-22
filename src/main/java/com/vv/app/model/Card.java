package com.vv.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String owner;        // "Vikas" or "Varsha"
    private String type;         // "Credit" or "Debit"
    private String name;         // Card name e.g. "HDFC Regalia"
    private String bank;
    private String network;      // Visa, Mastercard, RuPay, Amex

    @Column(name = "card_number_masked")
    private String cardNumberMasked;  // stored as encrypted/masked e.g. "4111111111111111"

    @Column(name = "valid_from")
    private String validFrom;    // MM/YY

    @Column(name = "valid_thru")
    private String validThru;    // MM/YY

    // NO CVV stored ever

    @Column(name = "card_limit")
    private String cardLimit;

    private String fee;          // Annual fee
    private String gradient;     // gradient key e.g. "0"
    private String textColor;    // "white" or "dark"

    @Column(columnDefinition = "TEXT")
    private String benefits;     // JSON string of benefits array

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Card() { this.createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBank() { return bank; }
    public void setBank(String bank) { this.bank = bank; }
    public String getNetwork() { return network; }
    public void setNetwork(String network) { this.network = network; }
    public String getCardNumberMasked() { return cardNumberMasked; }
    public void setCardNumberMasked(String v) { this.cardNumberMasked = v; }
    public String getValidFrom() { return validFrom; }
    public void setValidFrom(String v) { this.validFrom = v; }
    public String getValidThru() { return validThru; }
    public void setValidThru(String v) { this.validThru = v; }
    public String getCardLimit() { return cardLimit; }
    public void setCardLimit(String v) { this.cardLimit = v; }
    public String getFee() { return fee; }
    public void setFee(String fee) { this.fee = fee; }
    public String getGradient() { return gradient; }
    public void setGradient(String gradient) { this.gradient = gradient; }
    public String getTextColor() { return textColor; }
    public void setTextColor(String textColor) { this.textColor = textColor; }
    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
}
package com.vv.app.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "card_transactions")
public class CardTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_id", nullable = false)
    private Long cardId;

    private String owner;           // Vikas or Varsha
    private String description;
    private BigDecimal amount;
    private String category;
    private LocalDate date;

    @Column(name = "bill_cycle")    // e.g. "2026-04" — which billing cycle this belongs to
    private String billCycle;

    @Column(name = "bill_paid")
    private boolean billPaid = false;

    @Column(name = "bill_paid_at")
    private LocalDateTime billPaidAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public CardTransaction() { this.createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCardId() { return cardId; }
    public void setCardId(Long cardId) { this.cardId = cardId; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getBillCycle() { return billCycle; }
    public void setBillCycle(String billCycle) { this.billCycle = billCycle; }
    public boolean isBillPaid() { return billPaid; }
    public void setBillPaid(boolean billPaid) { this.billPaid = billPaid; }
    public LocalDateTime getBillPaidAt() { return billPaidAt; }
    public void setBillPaidAt(LocalDateTime billPaidAt) { this.billPaidAt = billPaidAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
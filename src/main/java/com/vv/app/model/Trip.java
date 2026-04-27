package com.vv.app.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="trips")
public class Trip {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String slug, country, title, destination;
    @Column(name="start_date") private LocalDate startDate;
    @Column(name="end_date") private LocalDate endDate;
    @Column(name="budget_inr") private BigDecimal budgetInr;
    @Column(name="currency_code") private String currencyCode;
    @Column(name="cover_emoji") private String coverEmoji;
    private String status;
    @Column(name="created_at") private LocalDateTime createdAt;
    public Trip(){this.createdAt=LocalDateTime.now();}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getSlug(){return slug;} public void setSlug(String s){this.slug=s;}
    public String getCountry(){return country;} public void setCountry(String s){this.country=s;}
    public String getTitle(){return title;} public void setTitle(String s){this.title=s;}
    public String getDestination(){return destination;} public void setDestination(String s){this.destination=s;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate d){this.startDate=d;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate d){this.endDate=d;}
    public BigDecimal getBudgetInr(){return budgetInr;} public void setBudgetInr(BigDecimal b){this.budgetInr=b;}
    public String getCurrencyCode(){return currencyCode;} public void setCurrencyCode(String s){this.currencyCode=s;}
    public String getCoverEmoji(){return coverEmoji;} public void setCoverEmoji(String s){this.coverEmoji=s;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime d){this.createdAt=d;}
}
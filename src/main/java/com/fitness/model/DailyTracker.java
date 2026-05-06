package com.fitness.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "DAILY_TRACKER")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailyTracker {

    @Id
    @Column(name = "log_id")
    private String logId;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "log_date", nullable = false)
    private LocalDate logDate;

    @Column(name = "weight", nullable = false)
    private BigDecimal weight;

    @Column(name = "calories", nullable = false)
    private BigDecimal calories;

    @Column(name = "steps", nullable = false)
    private Integer steps;

    @Column(name = "protein", nullable = false)
    private BigDecimal protein;

    @Column(name = "fiber", nullable = false)
    private BigDecimal fiber;

    @Column(name = "water", nullable = false)
    private BigDecimal water;

    @Column(name = "gym", nullable = false)
    private Boolean gymDone;
    
    @Column(name = "vitamins", nullable = false)
    private Boolean vitamins;

    @Column(name = "notes")
    private String notes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
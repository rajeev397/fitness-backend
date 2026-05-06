package com.fitness.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "USER_GOALS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Goal {

    @Id
    @Column(name = "goal_id")
    private String goalId;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "daily_protein_goal", nullable = false)
    private BigDecimal dailyProteinGoal;

    @Column(name = "daily_fiber_goal", nullable = false)
    private BigDecimal dailyFiberGoal;

    @Column(name = "daily_steps_goal", nullable = false)
    private Integer dailyStepsGoal;

    @Column(name = "daily_water_goal", nullable = false)
    private BigDecimal dailyWaterGoal;

    @Column(name = "daily_calorie_goal", nullable = false)
    private BigDecimal dailyCalorieGoal;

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
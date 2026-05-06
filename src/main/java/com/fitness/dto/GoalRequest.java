package com.fitness.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoalRequest {

    @NotNull(message = "Protein goal is required")
    @DecimalMin(value = "0.0", message = "Protein goal must be positive")
    private BigDecimal dailyProteinGoal;

    @NotNull(message = "Fiber goal is required")
    @DecimalMin(value = "0.0", message = "Fiber goal must be positive")
    private BigDecimal dailyFiberGoal;

    @NotNull(message = "Steps goal is required")
    @Min(value = 0, message = "Steps goal must be positive")
    private Integer dailyStepsGoal;

    @NotNull(message = "Water goal is required")
    @DecimalMin(value = "0.0", message = "Water goal must be positive")
    private BigDecimal dailyWaterGoal;

    @NotNull(message = "Calorie goal is required")
    @DecimalMin(value = "0.0", message = "Calorie goal must be positive")
    private BigDecimal dailyCalorieGoal;
}
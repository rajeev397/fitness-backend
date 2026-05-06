package com.fitness.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DailyTrackerRequest {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal weight;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal calories;

    @NotNull
    @Min(0)
    private Integer steps;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal protein;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal fiber;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal water;

    @NotNull
    private Boolean gymDone;
    
    @NotNull
    private Boolean vitamins;

    private String notes;
}
package com.fitness.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal dailyProteinGoal;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal dailyFiberGoal;

    @NotNull
    @Min(0)
    private Integer dailyStepsGoal;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal dailyWaterGoal;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal dailyCalorieGoal;
}
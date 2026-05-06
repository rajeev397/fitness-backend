package com.fitness.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {

    private String userId;
    private String firstName;
    private String lastName;
    private String email;

    private GoalDetails goals;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GoalDetails {
        private String goalId;
        private BigDecimal dailyProteinGoal;
        private BigDecimal dailyFiberGoal;
        private Integer dailyStepsGoal;
        private BigDecimal dailyWaterGoal;
        private BigDecimal dailyCalorieGoal;
    }
}
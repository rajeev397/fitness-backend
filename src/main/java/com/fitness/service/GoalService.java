package com.fitness.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fitness.dto.GoalRequest;
import com.fitness.model.Goal;
import com.fitness.repository.GoalRepository;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    public Goal getGoalsByUserId(String userId) {
        return goalRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException(
                        "Goals not found for userId: " + userId
                ));
    }

    @Transactional
    public Goal updateUserGoal(String userId, GoalRequest request) {

        Goal goal = getGoalsByUserId(userId);

        goal.setDailyProteinGoal(request.getDailyProteinGoal());
        goal.setDailyFiberGoal(request.getDailyFiberGoal());
        goal.setDailyStepsGoal(request.getDailyStepsGoal());
        goal.setDailyWaterGoal(request.getDailyWaterGoal());
        goal.setDailyCalorieGoal(request.getDailyCalorieGoal());

        return goalRepository.save(goal);
    }
}
package com.fitness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fitness.dto.MessageResponse;
import com.fitness.dto.GoalRequest;
import com.fitness.model.Goal;
import com.fitness.service.GoalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/goals")
public class GoalController {

    @Autowired
    private GoalService goalService;

    @GetMapping("/me")
    public Goal getMyGoals(@RequestParam String userId) {
        return goalService.getGoalsByUserId(userId);
    }
    
    @PutMapping
    public MessageResponse updateUserGoal(
            @RequestParam String userId,
            @Valid
            @RequestBody GoalRequest request) {

        Goal goal = goalService.updateUserGoal(userId, request);
        String message = "Updated goals for userId " + goal.getUserId();
        return new MessageResponse(message);
    }
    
}
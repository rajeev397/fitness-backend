package com.fitness.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fitness.dto.UserProfileResponse;
import com.fitness.dto.UserRequest;
import com.fitness.dto.UserUpdateRequest;
import com.fitness.model.Goal;
import com.fitness.model.User;
import com.fitness.repository.GoalRepository;
import com.fitness.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private GoalRepository goalRepository;

    @Transactional
    public User registerUser(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException(
                    "User already exists with email: " + request.getEmail()
            );
        }

        String userId = UUID.randomUUID().toString();

        User user = new User();
        user.setUserId(userId);
        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());

        User savedUser = userRepository.save(user);

        Goal goal = new Goal();
        goal.setGoalId(UUID.randomUUID().toString());
        goal.setUserId(userId);

        goal.setDailyProteinGoal(request.getDailyProteinGoal());
        goal.setDailyFiberGoal(request.getDailyFiberGoal());
        goal.setDailyStepsGoal(request.getDailyStepsGoal());
        goal.setDailyWaterGoal(request.getDailyWaterGoal());
        goal.setDailyCalorieGoal(request.getDailyCalorieGoal());

        goalRepository.save(goal);

        return savedUser;
    }
    
    @Transactional
    public User updateUser(String userId, UserUpdateRequest request) {

    	User user = getUserById(userId);

        if (request.getFirstName() != null) {
        	user.setFirstName(request.getFirstName().trim());
        }

        if (request.getLastName() != null) {
        	user.setLastName(request.getLastName().trim());
        }

        if (request.getEmail() != null) {

        	if (!request.getEmail().equalsIgnoreCase(user.getEmail())) {
                boolean exists = userRepository.existsByEmail(request.getEmail());

                if (exists) {
                    throw new RuntimeException(
                            "Email already in use: " + request.getEmail()
                    );
                }
            }

            user.setEmail(request.getEmail());
        }

        return userRepository.save(user);
    }
    
    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(
                        "User not found with userId: " + userId
                ));
    }
    
    public UserProfileResponse getUserProfile(String userId) {

    	User user = getUserById(userId);

        Goal goal = goalRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException(
                        "Goals not found for userId: " + userId
                ));

        UserProfileResponse.GoalDetails goalDetails =
                new UserProfileResponse.GoalDetails(
                        goal.getGoalId(),
                        goal.getDailyProteinGoal(),
                        goal.getDailyFiberGoal(),
                        goal.getDailyStepsGoal(),
                        goal.getDailyWaterGoal(),
                        goal.getDailyCalorieGoal()
                );

        return new UserProfileResponse(
                user.getUserId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                goalDetails
        );
    }
    
    public User getUserByEmail(String email) {

        String normalizedEmail = email.trim().toLowerCase();
        return userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new RuntimeException(
                        "User not found with email: " + normalizedEmail
                ));
    }
}
package com.fitness.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fitness.dto.DailyTrackerHistoryResponse;
import com.fitness.dto.DailyTrackerRequest;
import com.fitness.model.DailyTracker;
import com.fitness.repository.DailyTrackerRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class DailyTrackerService {

    @Autowired
    private DailyTrackerRepository dailyTrackerRepository;
    
    @Autowired
    private UserService userService;

    public DailyTracker getDailyTracker(String userId) {
        return getTrackerByUserIdAndDate(userId, LocalDate.now());
    }
    
    public List<DailyTrackerHistoryResponse> getHistory(String userId, int days) {

        if (days <= 0 || days > 365) {
            throw new RuntimeException("Days must be between 1 and 365");
        }

        LocalDate today = LocalDate.now();
        LocalDate endDate = today.minusDays(1);
        LocalDate startDate = today.minusDays(days);

        long start = System.currentTimeMillis();

        List<DailyTrackerHistoryResponse> history =
                dailyTrackerRepository.findHistory(userId, startDate, endDate);

        System.out.println("History query took: " + (System.currentTimeMillis() - start) + " ms");

        return history;
    }
    
    @Transactional
    public DailyTracker upsertTodayLog(DailyTrackerRequest request) {

        // validate user exists
        userService.getUserById(request.getUserId());

        LocalDate today = LocalDate.now();

        DailyTracker tracker = dailyTrackerRepository
                .findByUserIdAndLogDate(request.getUserId(), today)
                .orElseGet(() -> {
                    DailyTracker newTracker = new DailyTracker();
                    newTracker.setLogId(UUID.randomUUID().toString());
                    newTracker.setUserId(request.getUserId());
                    newTracker.setLogDate(today);
                    return newTracker;
                });

        tracker.setWeight(request.getWeight());
        tracker.setCalories(request.getCalories());
        tracker.setSteps(request.getSteps());
        tracker.setProtein(request.getProtein());
        tracker.setFiber(request.getFiber());
        tracker.setWater(request.getWater());
        tracker.setGymDone(request.getGymDone());
        tracker.setVitamins(request.getVitamins());
        tracker.setNotes(request.getNotes());

        return dailyTrackerRepository.save(tracker);
    }
    
    @Transactional
    public DailyTracker updateDailyTracker(
            String userId,
            LocalDate date,
            DailyTrackerRequest request) {
    	
    	userService.getUserById(userId);

    	DailyTracker tracker = getTrackerByUserIdAndDate(userId, date);

        tracker.setWeight(request.getWeight());
        tracker.setCalories(request.getCalories());
        tracker.setSteps(request.getSteps());
        tracker.setProtein(request.getProtein());
        tracker.setFiber(request.getFiber());
        tracker.setWater(request.getWater());
        tracker.setGymDone(request.getGymDone());
        tracker.setVitamins(request.getVitamins());
        tracker.setNotes(request.getNotes());

        return dailyTrackerRepository.save(tracker);
    }
    
    public DailyTracker getTrackerByUserIdAndDate(String userId, LocalDate date) {
        return dailyTrackerRepository.findByUserIdAndLogDate(userId, date)
                .orElseThrow(() -> new RuntimeException(
                        "Daily tracker not found for userId: " + userId + " for date: " + date
                ));
    }
}
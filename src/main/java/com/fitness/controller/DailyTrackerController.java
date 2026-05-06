package com.fitness.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fitness.dto.DailyTrackerHistoryResponse;
import com.fitness.dto.DailyTrackerRequest;
import com.fitness.dto.MessageResponse;
import com.fitness.model.DailyTracker;
import com.fitness.service.DailyTrackerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/daily-tracker")
public class DailyTrackerController {

	    @Autowired
	    private DailyTrackerService dailyTrackerService;

	    @GetMapping("/today")
	    public DailyTracker getMyDailyTracker(@RequestParam String userId) {
	        return dailyTrackerService.getDailyTracker(userId);
	    }
	    
	    @GetMapping("/history")
	    public List<DailyTrackerHistoryResponse> getHistory(
	            @RequestParam String userId,
	            @RequestParam(defaultValue = "30") int days) {

	        return dailyTrackerService.getHistory(userId, days);
	    }
	    
	    @PostMapping
	    public MessageResponse createTodayLog(@Valid @RequestBody DailyTrackerRequest request) {

	        DailyTracker tracker = dailyTrackerService.upsertTodayLog(request);

	        String msg = "Saved daily tracker for userId "
	                + tracker.getUserId()
	                + " for date "
	                + tracker.getLogDate();

	        return new MessageResponse(msg);
	    }
	    
	    @PutMapping("/{date}")
	    public MessageResponse updateDailyTracker(
	            @PathVariable LocalDate date,
	            @RequestParam String userId,
	            @RequestBody DailyTrackerRequest request) {

	        DailyTracker tracker = dailyTrackerService.updateDailyTracker(userId, date, request);

	        String message = "Updated daily tracker for userId "
	                + tracker.getUserId()
	                + " for date "
	                + tracker.getLogDate();

	        return new MessageResponse(message);
	    }
}

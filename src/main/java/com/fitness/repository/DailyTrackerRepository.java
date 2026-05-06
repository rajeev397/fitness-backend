package com.fitness.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fitness.dto.DailyTrackerHistoryResponse;
import com.fitness.model.DailyTracker;

@Repository
public interface DailyTrackerRepository extends JpaRepository<DailyTracker, String> {
	
	Optional<DailyTracker> findByUserIdAndLogDate(String userId, LocalDate logDate);
	
	@Query("""
		    SELECT new com.fitness.dto.DailyTrackerHistoryResponse(
		        d.logId,
		        d.userId,
		        d.logDate,
		        d.weight,
		        d.calories,
		        d.steps,
		        d.protein,
		        d.fiber,
		        d.water,
		        d.gymDone,
		        d.vitamins,
		        d.notes
		    )
		    FROM DailyTracker d
		    WHERE d.userId = :userId
		      AND d.logDate BETWEEN :startDate AND :endDate
		    ORDER BY d.logDate DESC
		""")
		List<DailyTrackerHistoryResponse> findHistory(
		        @Param("userId") String userId,
		        @Param("startDate") LocalDate startDate,
		        @Param("endDate") LocalDate endDate
		);
	
	boolean existsByUserIdAndLogDate(String userId, LocalDate logDate);

}

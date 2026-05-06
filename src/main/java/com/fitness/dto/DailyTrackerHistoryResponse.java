package com.fitness.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DailyTrackerHistoryResponse(
        String logId,
        String userId,
        LocalDate logDate,
        BigDecimal weight,
        BigDecimal calories,
        Integer steps,
        BigDecimal protein,
        BigDecimal fiber,
        BigDecimal water,
        Boolean gymDone,
        Boolean vitamins,
        String notes
) {}
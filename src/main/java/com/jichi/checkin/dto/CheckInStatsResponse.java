package com.jichi.checkin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckInStatsResponse {

    private Long userId;
    private Integer totalCheckInDays;
    private Integer currentContinuousDays;
    private LocalDate lastCheckInDate;
    private Boolean todayCheckedIn;
}

package com.jichi.checkin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckInResponse {

    private boolean success;
    private String message;
    private Integer continuousDays;
    private Integer pointsEarned;
    private Integer bonusPoints;
}

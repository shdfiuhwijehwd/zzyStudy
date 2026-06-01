package com.jichi.checkin.service;

import com.jichi.checkin.dto.CheckInResponse;
import com.jichi.checkin.dto.CheckInStatsResponse;
import com.jichi.checkin.entity.CheckIn;
import com.jichi.checkin.repository.CheckInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CheckInService {

    private final CheckInRepository checkInRepository;

    private static final int BASE_POINTS = 10;
    private static final int STREAK_7_BONUS = 50;
    private static final int STREAK_30_BONUS = 200;

    @Transactional
    public CheckInResponse checkIn(Long userId) {
        LocalDate today = LocalDate.now();

        if (checkInRepository.findByUserIdAndCheckInDate(userId, today).isPresent()) {
            return CheckInResponse.builder()
                    .success(false)
                    .message("今日已签到，请勿重复签到")
                    .build();
        }

        int continuousDays = calculateContinuousDays(userId);
        int newContinuousDays = continuousDays + 1;

        int bonusPoints = 0;
        if (newContinuousDays % 30 == 0) {
            bonusPoints = STREAK_30_BONUS;
        } else if (newContinuousDays % 7 == 0) {
            bonusPoints = STREAK_7_BONUS;
        }

        CheckIn checkIn = CheckIn.builder()
                .userId(userId)
                .checkInDate(today)
                .continuousDays(newContinuousDays)
                .pointsEarned(BASE_POINTS)
                .bonusPoints(bonusPoints)
                .createTime(LocalDateTime.now())
                .build();
        checkInRepository.save(checkIn);

        String message = "签到成功！";
        if (bonusPoints > 0) {
            message += String.format("连续签到%d天，额外奖励%d积分！", newContinuousDays, bonusPoints);
        }

        return CheckInResponse.builder()
                .success(true)
                .message(message)
                .continuousDays(newContinuousDays)
                .pointsEarned(BASE_POINTS + bonusPoints)
                .bonusPoints(bonusPoints)
                .build();
    }

    public CheckInStatsResponse getStats(Long userId) {
        LocalDate today = LocalDate.now();
        boolean todayCheckedIn = checkInRepository.findByUserIdAndCheckInDate(userId, today).isPresent();

        int totalDays = (int) checkInRepository.countByUserId(userId);

        CheckIn lastCheckIn = checkInRepository.findTopByUserIdOrderByCheckInDateDesc(userId).orElse(null);

        int currentContinuousDays = 0;
        LocalDate lastCheckInDate = null;
        if (lastCheckIn != null) {
            lastCheckInDate = lastCheckIn.getCheckInDate();
            if (todayCheckedIn) {
                currentContinuousDays = lastCheckIn.getContinuousDays();
            } else if (lastCheckInDate.equals(today.minusDays(1))) {
                currentContinuousDays = lastCheckIn.getContinuousDays();
            }
        }

        return CheckInStatsResponse.builder()
                .userId(userId)
                .totalCheckInDays(totalDays)
                .currentContinuousDays(currentContinuousDays)
                .lastCheckInDate(lastCheckInDate)
                .todayCheckedIn(todayCheckedIn)
                .build();
    }

    private int calculateContinuousDays(Long userId) {
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        return checkInRepository.findByUserIdAndCheckInDate(userId, yesterday)
                .map(CheckIn::getContinuousDays)
                .orElse(0);
    }
}

package com.jichi.checkin.repository;

import com.jichi.checkin.entity.CheckIn;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface CheckInRepository extends JpaRepository<CheckIn, Long> {

    Optional<CheckIn> findByUserIdAndCheckInDate(Long userId, LocalDate checkInDate);

    int countByUserIdAndCheckInDateBetween(Long userId, LocalDate start, LocalDate end);

    Optional<CheckIn> findTopByUserIdOrderByCheckInDateDesc(Long userId);

    int countByUserId(Long userId);
}

package com.jichi.checkin.controller;

import com.jichi.checkin.dto.CheckInResponse;
import com.jichi.checkin.dto.CheckInStatsResponse;
import com.jichi.checkin.service.CheckInService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkin")
@RequiredArgsConstructor
public class CheckInController {

    private final CheckInService checkInService;

    @PostMapping
    public ResponseEntity<CheckInResponse> checkIn(@RequestParam Long userId) {
        CheckInResponse response = checkInService.checkIn(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stats/{userId}")
    public ResponseEntity<CheckInStatsResponse> getStats(@PathVariable Long userId) {
        CheckInStatsResponse response = checkInService.getStats(userId);
        return ResponseEntity.ok(response);
    }
}

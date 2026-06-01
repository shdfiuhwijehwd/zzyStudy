package com.jichi.checkin.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "check_in", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "check_in_date"})
})
public class CheckIn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "check_in_date", nullable = false)
    private LocalDate checkInDate;

    @Column(name = "continuous_days", nullable = false)
    private Integer continuousDays;

    @Column(name = "points_earned", nullable = false)
    private Integer pointsEarned;

    @Column(name = "bonus_points", nullable = false)
    @Builder.Default
    private Integer bonusPoints = 0;

    @Column(name = "create_time", nullable = false, updatable = false)
    private java.time.LocalDateTime createTime;
}

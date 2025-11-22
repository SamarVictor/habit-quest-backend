
package com.habitquest.dto;

import com.habitquest.model.CheckIn;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckInDto {
    private String id;
    private String userId;
    private String missionId;
    private String missionTitle;
    private LocalDate date;
    private String notes;
    private Integer pointsEarned;
    private LocalDateTime createdAt;
    
    public static CheckInDto fromEntity(CheckIn checkIn) {
        return CheckInDto.builder()
            .id(checkIn.getId())
            .userId(checkIn.getUser().getId())
            .missionId(checkIn.getMission().getId())
            .missionTitle(checkIn.getMission().getTitle())
            .date(checkIn.getDate())
            .notes(checkIn.getNotes())
            .pointsEarned(checkIn.getPointsEarned())
            .createdAt(checkIn.getCreatedAt())
            .build();
    }
}

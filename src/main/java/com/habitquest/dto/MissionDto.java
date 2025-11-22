
package com.habitquest.dto;

import com.habitquest.model.Mission;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MissionDto {
    private String id;
    private String title;
    private String description;
    private Integer points;
    private Boolean isActive;
    private String userId;
    private CategoryDto category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public static MissionDto fromEntity(Mission mission) {
        return MissionDto.builder()
            .id(mission.getId())
            .title(mission.getTitle())
            .description(mission.getDescription())
            .points(mission.getPoints())
            .isActive(mission.getIsActive())
            .userId(mission.getUser().getId())
            .category(mission.getCategory() != null ? CategoryDto.fromEntity(mission.getCategory()) : null)
            .createdAt(mission.getCreatedAt())
            .updatedAt(mission.getUpdatedAt())
            .build();
    }
}


package com.habitquest.dto;

import com.habitquest.model.Achievement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementDto {
    private String id;
    private String title;
    private String description;
    private String icon;
    private String requirement;
    private Integer threshold;
    private Integer points;
    private Boolean unlocked;
    private LocalDateTime unlockedAt;
    private Integer progress;
    
    public static AchievementDto fromEntity(Achievement achievement) {
        return AchievementDto.builder()
            .id(achievement.getId())
            .title(achievement.getTitle())
            .description(achievement.getDescription())
            .icon(achievement.getIcon())
            .requirement(achievement.getRequirement())
            .threshold(achievement.getThreshold())
            .points(achievement.getPoints())
            .unlocked(false)
            .progress(0)
            .build();
    }
}

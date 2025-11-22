
package com.habitquest.dto;

import com.habitquest.model.MissionCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {
    private String id;
    private String name;
    private String description;
    private String icon;
    private String color;
    private Integer missionCount;
    private LocalDateTime createdAt;
    
    public static CategoryDto fromEntity(MissionCategory category) {
        return CategoryDto.builder()
            .id(category.getId())
            .name(category.getName())
            .description(category.getDescription())
            .icon(category.getIcon())
            .color(category.getColor())
            .missionCount(category.getMissions() != null ? category.getMissions().size() : 0)
            .createdAt(category.getCreatedAt())
            .build();
    }
}

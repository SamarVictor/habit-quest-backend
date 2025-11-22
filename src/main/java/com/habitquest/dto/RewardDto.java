
package com.habitquest.dto;

import com.habitquest.model.Reward;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RewardDto {
    private String id;
    private String title;
    private String description;
    private Integer pointsCost;
    private String category;
    private String imageUrl;
    private Integer stock;
    private Boolean isAvailable;
    private Long redemptionCount;
    private LocalDateTime createdAt;
    
    public static RewardDto fromEntity(Reward reward) {
        return RewardDto.builder()
            .id(reward.getId())
            .title(reward.getTitle())
            .description(reward.getDescription())
            .pointsCost(reward.getPointsCost())
            .category(reward.getCategory())
            .imageUrl(reward.getImageUrl())
            .stock(reward.getStock())
            .isAvailable(reward.getIsAvailable())
            .redemptionCount(0L)
            .createdAt(reward.getCreatedAt())
            .build();
    }
}

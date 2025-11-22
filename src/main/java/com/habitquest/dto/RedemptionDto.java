
package com.habitquest.dto;

import com.habitquest.model.RewardRedemption;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RedemptionDto {
    private String id;
    private String userId;
    private String userName;
    private RewardDto reward;
    private String voucherCode;
    private Integer pointsSpent;
    private String status;
    private LocalDateTime redeemedAt;
    
    public static RedemptionDto fromEntity(RewardRedemption redemption) {
        return RedemptionDto.builder()
            .id(redemption.getId())
            .userId(redemption.getUser().getId())
            .userName(redemption.getUser().getName())
            .reward(RewardDto.fromEntity(redemption.getReward()))
            .voucherCode(redemption.getVoucherCode())
            .pointsSpent(redemption.getPointsSpent())
            .status(redemption.getStatus())
            .redeemedAt(redemption.getRedeemedAt())
            .build();
    }
}

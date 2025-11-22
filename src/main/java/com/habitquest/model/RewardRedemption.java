
package com.habitquest.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "reward_redemptions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class RewardRedemption {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reward_id", nullable = false)
    private Reward reward;
    
    @Column(unique = true, nullable = false)
    private String voucherCode;
    
    @Column(nullable = false)
    private Integer pointsSpent;
    
    @Column(nullable = false)
    @Builder.Default
    private String status = "completed";
    
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime redeemedAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
}


package com.habitquest.repository;

import com.habitquest.model.RewardRedemption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RewardRedemptionRepository extends JpaRepository<RewardRedemption, String> {
    
    List<RewardRedemption> findByUserIdOrderByRedeemedAtDesc(String userId);
    
    List<RewardRedemption> findByUserIdAndStatusOrderByRedeemedAtDesc(String userId, String status);
    
    @Query("SELECT COUNT(rr) FROM RewardRedemption rr WHERE rr.user.id = :userId")
    Long countByUserId(@Param("userId") String userId);
    
    @Query("SELECT SUM(rr.pointsSpent) FROM RewardRedemption rr WHERE rr.user.id = :userId")
    Long sumPointsSpentByUserId(@Param("userId") String userId);
    
    @Query("SELECT rr FROM RewardRedemption rr WHERE rr.redeemedAt BETWEEN :startDate AND :endDate ORDER BY rr.redeemedAt DESC")
    List<RewardRedemption> findByDateRange(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT rr FROM RewardRedemption rr WHERE rr.user.id = :userId AND rr.redeemedAt BETWEEN :startDate AND :endDate ORDER BY rr.redeemedAt DESC")
    List<RewardRedemption> findByUserIdAndDateRange(
        @Param("userId") String userId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT COUNT(rr) FROM RewardRedemption rr WHERE DATE(rr.redeemedAt) = CURRENT_DATE")
    Long countTodayRedemptions();
    
    @Query("SELECT COUNT(rr) FROM RewardRedemption rr WHERE rr.reward.id = :rewardId")
    Long countByRewardId(@Param("rewardId") String rewardId);
}

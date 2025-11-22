
package com.habitquest.repository;

import com.habitquest.model.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RewardRepository extends JpaRepository<Reward, String> {
    
    List<Reward> findByIsAvailableTrueOrderByPointsCostAsc();
    
    List<Reward> findByCategoryAndIsAvailableTrueOrderByPointsCostAsc(String category);
    
    @Query("SELECT r FROM Reward r WHERE r.isAvailable = true AND (r.title LIKE %:search% OR r.description LIKE %:search%) ORDER BY r.pointsCost ASC")
    List<Reward> searchAvailableRewards(@Param("search") String search);
    
    @Query("SELECT COUNT(r) FROM Reward r WHERE r.isAvailable = true")
    Long countActiveRewards();
}

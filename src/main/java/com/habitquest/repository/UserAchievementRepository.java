
package com.habitquest.repository;

import com.habitquest.model.UserAchievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAchievementRepository extends JpaRepository<UserAchievement, String> {
    
    List<UserAchievement> findByUserId(String userId);
    
    Optional<UserAchievement> findByUserIdAndAchievementId(String userId, String achievementId);
    
    boolean existsByUserIdAndAchievementId(String userId, String achievementId);
    
    @Query("SELECT COUNT(ua) FROM UserAchievement ua WHERE ua.user.id = :userId")
    Long countByUserId(@Param("userId") String userId);
    
    @Query("SELECT SUM(a.points) FROM UserAchievement ua JOIN ua.achievement a WHERE ua.user.id = :userId")
    Long sumBonusPointsByUserId(@Param("userId") String userId);
}

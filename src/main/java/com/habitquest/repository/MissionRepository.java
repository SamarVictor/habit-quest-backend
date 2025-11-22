
package com.habitquest.repository;

import com.habitquest.model.Mission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MissionRepository extends JpaRepository<Mission, String> {
    
    List<Mission> findByUserIdOrderByCreatedAtDesc(String userId);
    
    List<Mission> findByUserIdAndIsActiveOrderByCreatedAtDesc(String userId, Boolean isActive);
    
    Optional<Mission> findByIdAndUserId(String id, String userId);
    
    @Query("SELECT COUNT(m) FROM Mission m WHERE m.user.id = :userId AND m.isActive = true")
    Long countActiveMissionsByUserId(@Param("userId") String userId);
}

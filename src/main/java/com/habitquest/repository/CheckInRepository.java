
package com.habitquest.repository;

import com.habitquest.model.CheckIn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CheckInRepository extends JpaRepository<CheckIn, String> {
    
    List<CheckIn> findByUserIdOrderByCreatedAtDesc(String userId);
    
    List<CheckIn> findByMissionIdOrderByDateDesc(String missionId);
    
    Optional<CheckIn> findByMissionIdAndDate(String missionId, LocalDate date);
    
    boolean existsByMissionIdAndDate(String missionId, LocalDate date);
    
    @Query("SELECT COUNT(c) FROM CheckIn c WHERE c.user.id = :userId")
    Long countByUserId(@Param("userId") String userId);
    
    @Query("SELECT SUM(c.pointsEarned) FROM CheckIn c WHERE c.user.id = :userId")
    Long sumPointsByUserId(@Param("userId") String userId);
    
    @Query("SELECT c FROM CheckIn c WHERE c.user.id = :userId AND c.createdAt BETWEEN :startDate AND :endDate ORDER BY c.createdAt DESC")
    List<CheckIn> findByUserIdAndDateRange(
        @Param("userId") String userId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT c FROM CheckIn c WHERE c.createdAt BETWEEN :startDate AND :endDate ORDER BY c.createdAt DESC")
    List<CheckIn> findByDateRange(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
}

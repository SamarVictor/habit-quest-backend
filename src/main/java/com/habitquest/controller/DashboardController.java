
package com.habitquest.controller;

import com.habitquest.repository.CheckInRepository;
import com.habitquest.repository.MissionRepository;
import com.habitquest.repository.UserAchievementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    
    private final CheckInRepository checkInRepository;
    private final MissionRepository missionRepository;
    private final UserAchievementRepository userAchievementRepository;
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        String userId = getCurrentUserId();
        
        Long totalCheckIns = checkInRepository.countByUserId(userId);
        Long totalPoints = checkInRepository.sumPointsByUserId(userId);
        Long activeMissions = missionRepository.countActiveMissionsByUserId(userId);
        Long totalAchievements = userAchievementRepository.countByUserId(userId);
        Long bonusPoints = userAchievementRepository.sumBonusPointsByUserId(userId);
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCheckIns", totalCheckIns != null ? totalCheckIns : 0);
        stats.put("totalPoints", totalPoints != null ? totalPoints : 0);
        stats.put("activeMissions", activeMissions != null ? activeMissions : 0);
        stats.put("totalAchievements", totalAchievements != null ? totalAchievements : 0);
        stats.put("bonusPoints", bonusPoints != null ? bonusPoints : 0);
        
        return ResponseEntity.ok(stats);
    }
    
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}

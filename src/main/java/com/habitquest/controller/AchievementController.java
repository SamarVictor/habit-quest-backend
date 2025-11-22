
package com.habitquest.controller;

import com.habitquest.dto.AchievementDto;
import com.habitquest.service.AchievementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/achievements")
@RequiredArgsConstructor
public class AchievementController {
    
    private final AchievementService achievementService;
    
    @GetMapping
    public ResponseEntity<List<AchievementDto>> getAchievements() {
        String userId = getCurrentUserId();
        List<AchievementDto> achievements = achievementService.getUserAchievements(userId);
        return ResponseEntity.ok(achievements);
    }
    
    @PostMapping("/check")
    public ResponseEntity<List<AchievementDto>> checkAchievements() {
        String userId = getCurrentUserId();
        List<AchievementDto> newlyUnlocked = achievementService.checkAndUnlockAchievements(userId);
        return ResponseEntity.ok(newlyUnlocked);
    }
    
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}

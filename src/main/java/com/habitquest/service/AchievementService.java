
package com.habitquest.service;

import com.habitquest.dto.AchievementDto;
import com.habitquest.exception.ResourceNotFoundException;
import com.habitquest.model.Achievement;
import com.habitquest.model.User;
import com.habitquest.model.UserAchievement;
import com.habitquest.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AchievementService {
    
    private final AchievementRepository achievementRepository;
    private final UserAchievementRepository userAchievementRepository;
    private final UserRepository userRepository;
    private final CheckInRepository checkInRepository;
    private final RewardRedemptionRepository redemptionRepository;
    
    public List<AchievementDto> getUserAchievements(String userId) {
        List<Achievement> achievements = achievementRepository.findAllByOrderByThresholdAsc();
        List<UserAchievement> userAchievements = userAchievementRepository.findByUserId(userId);
        
        Map<String, UserAchievement> unlockedMap = userAchievements.stream()
            .collect(Collectors.toMap(
                ua -> ua.getAchievement().getId(),
                ua -> ua
            ));
        
        // Get user stats
        Long missionsCompleted = checkInRepository.countByUserId(userId);
        Long totalPoints = checkInRepository.sumPointsByUserId(userId);
        Long redemptionsCount = redemptionRepository.countByUserId(userId);
        
        return achievements.stream()
            .map(achievement -> {
                AchievementDto dto = AchievementDto.fromEntity(achievement);
                
                UserAchievement userAchievement = unlockedMap.get(achievement.getId());
                if (userAchievement != null) {
                    dto.setUnlocked(true);
                    dto.setUnlockedAt(userAchievement.getUnlockedAt());
                    dto.setProgress(100);
                } else {
                    dto.setUnlocked(false);
                    dto.setProgress(calculateProgress(achievement, missionsCompleted, totalPoints, redemptionsCount));
                }
                
                return dto;
            })
            .collect(Collectors.toList());
    }
    
    @Transactional
    public List<AchievementDto> checkAndUnlockAchievements(String userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        List<Achievement> allAchievements = achievementRepository.findAll();
        List<UserAchievement> userAchievements = userAchievementRepository.findByUserId(userId);
        
        List<String> unlockedIds = userAchievements.stream()
            .map(ua -> ua.getAchievement().getId())
            .collect(Collectors.toList());
        
        // Get user stats
        Long missionsCompleted = checkInRepository.countByUserId(userId);
        Long totalPoints = checkInRepository.sumPointsByUserId(userId);
        Long redemptionsCount = redemptionRepository.countByUserId(userId);
        
        List<AchievementDto> newlyUnlocked = new ArrayList<>();
        
        for (Achievement achievement : allAchievements) {
            if (unlockedIds.contains(achievement.getId())) {
                continue; // Already unlocked
            }
            
            boolean shouldUnlock = false;
            switch (achievement.getRequirement()) {
                case "missions_count":
                    shouldUnlock = missionsCompleted >= achievement.getThreshold();
                    break;
                case "points_total":
                    shouldUnlock = totalPoints >= achievement.getThreshold();
                    break;
                case "redemptions_count":
                    shouldUnlock = redemptionsCount >= achievement.getThreshold();
                    break;
            }
            
            if (shouldUnlock) {
                // Create UserAchievement
                UserAchievement userAchievement = UserAchievement.builder()
                    .user(user)
                    .achievement(achievement)
                    .unlockedAt(LocalDateTime.now())
                    .build();
                userAchievementRepository.save(userAchievement);
                
                // Award bonus points
                user.setPoints(user.getPoints() + achievement.getPoints());
                userRepository.save(user);
                
                AchievementDto dto = AchievementDto.fromEntity(achievement);
                dto.setUnlocked(true);
                dto.setUnlockedAt(userAchievement.getUnlockedAt());
                dto.setProgress(100);
                newlyUnlocked.add(dto);
            }
        }
        
        return newlyUnlocked;
    }
    
    private Integer calculateProgress(Achievement achievement, Long missionsCompleted, Long totalPoints, Long redemptionsCount) {
        long current = 0;
        switch (achievement.getRequirement()) {
            case "missions_count":
                current = missionsCompleted != null ? missionsCompleted : 0;
                break;
            case "points_total":
                current = totalPoints != null ? totalPoints : 0;
                break;
            case "redemptions_count":
                current = redemptionsCount != null ? redemptionsCount : 0;
                break;
        }
        
        int progress = (int) Math.min(100, (current * 100) / achievement.getThreshold());
        return progress;
    }
}

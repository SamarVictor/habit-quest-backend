
package com.habitquest.service;

import com.habitquest.dto.CheckInDto;
import com.habitquest.dto.CheckInRequest;
import com.habitquest.exception.BadRequestException;
import com.habitquest.exception.ResourceNotFoundException;
import com.habitquest.model.CheckIn;
import com.habitquest.model.Mission;
import com.habitquest.model.User;
import com.habitquest.repository.CheckInRepository;
import com.habitquest.repository.MissionRepository;
import com.habitquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CheckInService {
    
    private final CheckInRepository checkInRepository;
    private final MissionRepository missionRepository;
    private final UserRepository userRepository;
    private final AchievementService achievementService;
    
    public List<CheckInDto> getUserCheckIns(String userId, String missionId) {
        List<CheckIn> checkIns;
        if (missionId != null) {
            checkIns = checkInRepository.findByMissionIdOrderByDateDesc(missionId);
        } else {
            checkIns = checkInRepository.findByUserIdOrderByCreatedAtDesc(userId);
        }
        
        return checkIns.stream()
            .map(CheckInDto::fromEntity)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public CheckInDto createCheckIn(CheckInRequest request, String userId) {
        Mission mission = missionRepository.findByIdAndUserId(request.getMissionId(), userId)
            .orElseThrow(() -> new ResourceNotFoundException("Missão não encontrada"));
        
        if (!mission.getIsActive()) {
            throw new BadRequestException("Missão está inativa");
        }
        
        LocalDate today = LocalDate.now();
        if (checkInRepository.existsByMissionIdAndDate(mission.getId(), today)) {
            throw new BadRequestException("Você já fez check-in nesta missão hoje");
        }
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        // Criar check-in
        CheckIn checkIn = CheckIn.builder()
            .user(user)
            .mission(mission)
            .date(today)
            .notes(request.getNotes())
            .pointsEarned(mission.getPoints())
            .build();
        
        checkIn = checkInRepository.save(checkIn);
        
        // Atualizar pontos do usuário
        user.setPoints(user.getPoints() + mission.getPoints());
        userRepository.save(user);
        
        // Verificar conquistas (async, não bloqueia o check-in)
        try {
            achievementService.checkAndUnlockAchievements(userId);
        } catch (Exception e) {
            // Log error but don't fail the check-in
            System.err.println("Error checking achievements: " + e.getMessage());
        }
        
        return CheckInDto.fromEntity(checkIn);
    }
}

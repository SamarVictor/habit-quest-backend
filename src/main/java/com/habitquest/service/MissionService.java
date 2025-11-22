
package com.habitquest.service;

import com.habitquest.dto.MissionDto;
import com.habitquest.dto.MissionRequest;
import com.habitquest.exception.BadRequestException;
import com.habitquest.exception.ResourceNotFoundException;
import com.habitquest.exception.UnauthorizedException;
import com.habitquest.model.Mission;
import com.habitquest.model.MissionCategory;
import com.habitquest.model.User;
import com.habitquest.repository.MissionCategoryRepository;
import com.habitquest.repository.MissionRepository;
import com.habitquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MissionService {
    
    private final MissionRepository missionRepository;
    private final UserRepository userRepository;
    private final MissionCategoryRepository categoryRepository;
    
    public List<MissionDto> getUserMissions(String userId, Boolean isActive) {
        List<Mission> missions;
        if (isActive != null) {
            missions = missionRepository.findByUserIdAndIsActiveOrderByCreatedAtDesc(userId, isActive);
        } else {
            missions = missionRepository.findByUserIdOrderByCreatedAtDesc(userId);
        }
        
        return missions.stream()
            .map(MissionDto::fromEntity)
            .collect(Collectors.toList());
    }
    
    public MissionDto getMissionById(String missionId, String userId) {
        Mission mission = missionRepository.findByIdAndUserId(missionId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Missão não encontrada"));
        
        return MissionDto.fromEntity(mission);
    }
    
    @Transactional
    public MissionDto createMission(MissionRequest request, String userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        Mission mission = Mission.builder()
            .title(request.getTitle())
            .description(request.getDescription())
            .points(request.getPoints())
            .isActive(request.getIsActive() != null ? request.getIsActive() : true)
            .user(user)
            .build();
        
        if (request.getCategoryId() != null) {
            MissionCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
            mission.setCategory(category);
        }
        
        mission = missionRepository.save(mission);
        return MissionDto.fromEntity(mission);
    }
    
    @Transactional
    public MissionDto updateMission(String missionId, MissionRequest request, String userId) {
        Mission mission = missionRepository.findByIdAndUserId(missionId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Missão não encontrada"));
        
        if (request.getTitle() != null) {
            mission.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            mission.setDescription(request.getDescription());
        }
        if (request.getPoints() != null) {
            mission.setPoints(request.getPoints());
        }
        if (request.getIsActive() != null) {
            mission.setIsActive(request.getIsActive());
        }
        if (request.getCategoryId() != null) {
            MissionCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
            mission.setCategory(category);
        }
        
        mission = missionRepository.save(mission);
        return MissionDto.fromEntity(mission);
    }
    
    @Transactional
    public void deleteMission(String missionId, String userId) {
        Mission mission = missionRepository.findByIdAndUserId(missionId, userId)
            .orElseThrow(() -> new ResourceNotFoundException("Missão não encontrada"));
        
        missionRepository.delete(mission);
    }
}

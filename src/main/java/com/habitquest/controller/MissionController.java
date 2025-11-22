
package com.habitquest.controller;

import com.habitquest.dto.MissionDto;
import com.habitquest.dto.MissionRequest;
import com.habitquest.service.MissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/missions")
@RequiredArgsConstructor
public class MissionController {
    
    private final MissionService missionService;
    
    @GetMapping
    public ResponseEntity<List<MissionDto>> getMissions(@RequestParam(required = false) Boolean isActive) {
        String userId = getCurrentUserId();
        List<MissionDto> missions = missionService.getUserMissions(userId, isActive);
        return ResponseEntity.ok(missions);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MissionDto> getMissionById(@PathVariable String id) {
        String userId = getCurrentUserId();
        MissionDto mission = missionService.getMissionById(id, userId);
        return ResponseEntity.ok(mission);
    }
    
    @PostMapping
    public ResponseEntity<MissionDto> createMission(@Valid @RequestBody MissionRequest request) {
        String userId = getCurrentUserId();
        MissionDto mission = missionService.createMission(request, userId);
        return new ResponseEntity<>(mission, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MissionDto> updateMission(
        @PathVariable String id,
        @Valid @RequestBody MissionRequest request
    ) {
        String userId = getCurrentUserId();
        MissionDto mission = missionService.updateMission(id, request, userId);
        return ResponseEntity.ok(mission);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMission(@PathVariable String id) {
        String userId = getCurrentUserId();
        missionService.deleteMission(id, userId);
        return ResponseEntity.noContent().build();
    }
    
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // In a real implementation, extract userId from JWT claims
        return authentication.getName(); // This is just a placeholder
    }
}

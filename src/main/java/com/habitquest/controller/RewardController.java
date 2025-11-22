
package com.habitquest.controller;

import com.habitquest.dto.RedemptionDto;
import com.habitquest.dto.RewardDto;
import com.habitquest.dto.RewardRequest;
import com.habitquest.service.RewardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rewards")
@RequiredArgsConstructor
public class RewardController {
    
    private final RewardService rewardService;
    
    @GetMapping
    public ResponseEntity<List<RewardDto>> getRewards(
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String search
    ) {
        List<RewardDto> rewards = rewardService.getAvailableRewards(category, search);
        return ResponseEntity.ok(rewards);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RewardDto> getRewardById(@PathVariable String id) {
        RewardDto reward = rewardService.getRewardById(id);
        return ResponseEntity.ok(reward);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RewardDto> createReward(@Valid @RequestBody RewardRequest request) {
        RewardDto reward = rewardService.createReward(request);
        return new ResponseEntity<>(reward, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RewardDto> updateReward(
        @PathVariable String id,
        @Valid @RequestBody RewardRequest request
    ) {
        RewardDto reward = rewardService.updateReward(id, request);
        return ResponseEntity.ok(reward);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteReward(@PathVariable String id) {
        rewardService.deleteReward(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{id}/redeem")
    public ResponseEntity<RedemptionDto> redeemReward(@PathVariable String id) {
        String userId = getCurrentUserId();
        RedemptionDto redemption = rewardService.redeemReward(id, userId);
        return new ResponseEntity<>(redemption, HttpStatus.CREATED);
    }
    
    @GetMapping("/redemptions")
    public ResponseEntity<List<RedemptionDto>> getRedemptions(@RequestParam(required = false) String status) {
        String userId = getCurrentUserId();
        List<RedemptionDto> redemptions = rewardService.getUserRedemptions(userId, status);
        return ResponseEntity.ok(redemptions);
    }
    
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}

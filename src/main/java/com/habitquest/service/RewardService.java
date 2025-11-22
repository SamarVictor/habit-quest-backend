
package com.habitquest.service;

import com.habitquest.dto.RedemptionDto;
import com.habitquest.dto.RewardDto;
import com.habitquest.dto.RewardRequest;
import com.habitquest.exception.BadRequestException;
import com.habitquest.exception.ResourceNotFoundException;
import com.habitquest.model.Reward;
import com.habitquest.model.RewardRedemption;
import com.habitquest.model.User;
import com.habitquest.repository.RewardRedemptionRepository;
import com.habitquest.repository.RewardRepository;
import com.habitquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RewardService {
    
    private final RewardRepository rewardRepository;
    private final RewardRedemptionRepository redemptionRepository;
    private final UserRepository userRepository;
    
    public List<RewardDto> getAvailableRewards(String category, String search) {
        List<Reward> rewards;
        
        if (search != null && !search.isEmpty()) {
            rewards = rewardRepository.searchAvailableRewards(search);
        } else if (category != null && !category.isEmpty()) {
            rewards = rewardRepository.findByCategoryAndIsAvailableTrueOrderByPointsCostAsc(category);
        } else {
            rewards = rewardRepository.findByIsAvailableTrueOrderByPointsCostAsc();
        }
        
        return rewards.stream()
            .map(reward -> {
                RewardDto dto = RewardDto.fromEntity(reward);
                Long count = redemptionRepository.countByRewardId(reward.getId());
                dto.setRedemptionCount(count);
                return dto;
            })
            .collect(Collectors.toList());
    }
    
    public RewardDto getRewardById(String rewardId) {
        Reward reward = rewardRepository.findById(rewardId)
            .orElseThrow(() -> new ResourceNotFoundException("Recompensa não encontrada"));
        
        RewardDto dto = RewardDto.fromEntity(reward);
        Long count = redemptionRepository.countByRewardId(reward.getId());
        dto.setRedemptionCount(count);
        return dto;
    }
    
    @Transactional
    public RewardDto createReward(RewardRequest request) {
        Reward reward = Reward.builder()
            .title(request.getTitle())
            .description(request.getDescription())
            .pointsCost(request.getPointsCost())
            .category(request.getCategory())
            .imageUrl(request.getImageUrl())
            .stock(request.getStock())
            .isAvailable(request.getIsAvailable() != null ? request.getIsAvailable() : true)
            .build();
        
        reward = rewardRepository.save(reward);
        return RewardDto.fromEntity(reward);
    }
    
    @Transactional
    public RewardDto updateReward(String rewardId, RewardRequest request) {
        Reward reward = rewardRepository.findById(rewardId)
            .orElseThrow(() -> new ResourceNotFoundException("Recompensa não encontrada"));
        
        if (request.getTitle() != null) {
            reward.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            reward.setDescription(request.getDescription());
        }
        if (request.getPointsCost() != null) {
            reward.setPointsCost(request.getPointsCost());
        }
        if (request.getCategory() != null) {
            reward.setCategory(request.getCategory());
        }
        if (request.getImageUrl() != null) {
            reward.setImageUrl(request.getImageUrl());
        }
        if (request.getStock() != null) {
            reward.setStock(request.getStock());
        }
        if (request.getIsAvailable() != null) {
            reward.setIsAvailable(request.getIsAvailable());
        }
        
        reward = rewardRepository.save(reward);
        return RewardDto.fromEntity(reward);
    }
    
    @Transactional
    public void deleteReward(String rewardId) {
        Reward reward = rewardRepository.findById(rewardId)
            .orElseThrow(() -> new ResourceNotFoundException("Recompensa não encontrada"));
        
        rewardRepository.delete(reward);
    }
    
    @Transactional
    public RedemptionDto redeemReward(String rewardId, String userId) {
        Reward reward = rewardRepository.findById(rewardId)
            .orElseThrow(() -> new ResourceNotFoundException("Recompensa não encontrada"));
        
        if (!reward.getIsAvailable()) {
            throw new BadRequestException("Esta recompensa não está disponível");
        }
        
        if (reward.getStock() != null && reward.getStock() <= 0) {
            throw new BadRequestException("Esta recompensa está fora de estoque");
        }
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        if (user.getPoints() < reward.getPointsCost()) {
            throw new BadRequestException("Você não tem pontos suficientes");
        }
        
        // Generate voucher code
        String voucherCode = generateVoucherCode();
        
        // Create redemption
        RewardRedemption redemption = RewardRedemption.builder()
            .user(user)
            .reward(reward)
            .voucherCode(voucherCode)
            .pointsSpent(reward.getPointsCost())
            .status("completed")
            .build();
        
        redemption = redemptionRepository.save(redemption);
        
        // Deduct points
        user.setPoints(user.getPoints() - reward.getPointsCost());
        userRepository.save(user);
        
        // Update stock
        if (reward.getStock() != null) {
            reward.setStock(reward.getStock() - 1);
            rewardRepository.save(reward);
        }
        
        return RedemptionDto.fromEntity(redemption);
    }
    
    public List<RedemptionDto> getUserRedemptions(String userId, String status) {
        List<RewardRedemption> redemptions;
        if (status != null && !status.isEmpty()) {
            redemptions = redemptionRepository.findByUserIdAndStatusOrderByRedeemedAtDesc(userId, status);
        } else {
            redemptions = redemptionRepository.findByUserIdOrderByRedeemedAtDesc(userId);
        }
        
        return redemptions.stream()
            .map(RedemptionDto::fromEntity)
            .collect(Collectors.toList());
    }
    
    private String generateVoucherCode() {
        return "HQ-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}


package com.habitquest.controller;

import com.habitquest.dto.CheckInDto;
import com.habitquest.dto.CheckInRequest;
import com.habitquest.service.CheckInService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checkins")
@RequiredArgsConstructor
public class CheckInController {
    
    private final CheckInService checkInService;
    
    @GetMapping
    public ResponseEntity<List<CheckInDto>> getCheckIns(@RequestParam(required = false) String missionId) {
        String userId = getCurrentUserId();
        List<CheckInDto> checkIns = checkInService.getUserCheckIns(userId, missionId);
        return ResponseEntity.ok(checkIns);
    }
    
    @PostMapping
    public ResponseEntity<CheckInDto> createCheckIn(@Valid @RequestBody CheckInRequest request) {
        String userId = getCurrentUserId();
        CheckInDto checkIn = checkInService.createCheckIn(request, userId);
        return new ResponseEntity<>(checkIn, HttpStatus.CREATED);
    }
    
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}


package com.habitquest.service;

import com.habitquest.dto.AuthResponse;
import com.habitquest.dto.LoginRequest;
import com.habitquest.dto.SignupRequest;
import com.habitquest.dto.UserDto;
import com.habitquest.exception.BadRequestException;
import com.habitquest.exception.UnauthorizedException;
import com.habitquest.model.User;
import com.habitquest.repository.UserRepository;
import com.habitquest.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    
    @Transactional
    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email já está em uso");
        }
        
        User user = User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .points(0)
            .level(1)
            .experience(0)
            .isAdmin(false)
            .build();
        
        user = userRepository.save(user);
        
        String token = generateToken(user);
        
        return AuthResponse.builder()
            .token(token)
            .type("Bearer")
            .user(UserDto.fromEntity(user))
            .build();
    }
    
    public AuthResponse login(LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
                )
            );
            
            User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Credenciais inválidas"));
            
            String token = generateToken(user);
            
            return AuthResponse.builder()
                .token(token)
                .type("Bearer")
                .user(UserDto.fromEntity(user))
                .build();
                
        } catch (Exception e) {
            throw new UnauthorizedException("Credenciais inválidas");
        }
    }
    
    private String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("points", user.getPoints());
        claims.put("isAdmin", user.getIsAdmin());
        
        UserDetails userDetails = org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .authorities(user.getIsAdmin() ? "ROLE_ADMIN" : "ROLE_USER")
            .build();
        
        return jwtUtil.generateToken(userDetails, claims);
    }
}


package com.habitquest.dto;

import com.habitquest.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private String id;
    private String name;
    private String email;
    private Integer points;
    private Integer level;
    private Integer experience;
    private Boolean isAdmin;
    private LocalDateTime createdAt;
    
    public static UserDto fromEntity(User user) {
        return UserDto.builder()
            .id(user.getId())
            .name(user.getName())
            .email(user.getEmail())
            .points(user.getPoints())
            .level(user.getLevel())
            .experience(user.getExperience())
            .isAdmin(user.getIsAdmin())
            .createdAt(user.getCreatedAt())
            .build();
    }
}


package com.habitquest.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MissionRequest {
    
    @NotBlank(message = "Título é obrigatório")
    private String title;
    
    private String description;
    
    @NotNull(message = "Pontos são obrigatórios")
    @Min(value = 1, message = "Pontos devem ser no mínimo 1")
    @Max(value = 100, message = "Pontos devem ser no máximo 100")
    private Integer points;
    
    private Boolean isActive;
    
    private String categoryId;
}

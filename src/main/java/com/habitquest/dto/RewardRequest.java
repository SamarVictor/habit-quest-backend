
package com.habitquest.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RewardRequest {
    
    @NotBlank(message = "Título é obrigatório")
    private String title;
    
    private String description;
    
    @NotNull(message = "Custo em pontos é obrigatório")
    @Min(value = 1, message = "Custo deve ser no mínimo 1 ponto")
    private Integer pointsCost;
    
    @NotBlank(message = "Categoria é obrigatória")
    private String category;
    
    private String imageUrl;
    
    private Integer stock;
    
    private Boolean isAvailable;
}

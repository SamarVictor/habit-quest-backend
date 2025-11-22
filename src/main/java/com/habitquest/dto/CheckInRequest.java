
package com.habitquest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CheckInRequest {
    
    @NotBlank(message = "Mission ID é obrigatório")
    private String missionId;
    
    private String notes;
}

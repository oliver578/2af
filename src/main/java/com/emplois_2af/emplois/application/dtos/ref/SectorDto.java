package com.emplois_2af.emplois.application.dtos.ref;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SectorDto {
    private Long id;
    @NotBlank(message = "Created by field is required")
    private String label;

}

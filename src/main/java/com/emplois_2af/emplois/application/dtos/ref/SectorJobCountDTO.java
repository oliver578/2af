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
public class SectorJobCountDTO {

    private Long id;

    @NotBlank(message = "name required")
    private String name;

    @NotBlank(message = "a count required")
    private int count;
}

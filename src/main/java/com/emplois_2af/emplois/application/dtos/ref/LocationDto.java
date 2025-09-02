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
public class LocationDto {

    private Long id;

    @NotBlank(message = "Country is required")
    private CountryDto country;

    @NotBlank(message = "name is required")
    private String name;


}

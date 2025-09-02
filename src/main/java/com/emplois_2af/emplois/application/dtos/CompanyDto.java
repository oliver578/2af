package com.emplois_2af.emplois.application.dtos;

import com.emplois_2af.emplois.application.dtos.ref.SectorDto;
import com.emplois_2af.emplois.domain.ref.Sector;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class CompanyDto extends UserDto {

    private boolean emailVerified;
    @NotBlank(message = "Company name is required")
    private String name;

    @NotBlank(message = "Company address is required")
    private String companyAddress;

    @NotBlank(message = "Tax identification number is required")
    private String taxIdentificationNumber;

    @NotBlank(message = "Website is required")
    private String website;

    @NotNull(message = "Creation date cannot be null")
    private Instant createdAt;
    @NotNull(message = "Creation date cannot be null")
    @PastOrPresent(message = "Update date must be in the past or present")
    private Instant updatedAt;

    @NotBlank(message = "Created by field is required")
    private String createdBy;

    @NotBlank(message = "Updated by field is required")
    private String updatedBy;
    private SectorDto sector;
    private long jobCount;
}

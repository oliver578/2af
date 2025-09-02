package com.emplois_2af.emplois.application.dtos;

import com.emplois_2af.emplois.application.dtos.ref.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobDto {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private boolean validated;
    private boolean activated;
    private int experienceYear;
    private Instant limitDate;

    private String skills;

    @NotNull(message = "Publication date cannot be null")
    private Instant publishedAt;

    @NotBlank(message = "Description is required")
    private String description;

    private int view;
    @Min(value = 0, message = "View count must be at least 0")
    private int postNumber;

    @NotNull(message = "Contract type cannot be null")
    private ContractTypeDto contractType;

    private DocumentDto document;

    private String profession;

    @NotNull(message = "Level cannot be null")
    private LevelDto level;

    @NotNull(message = "sector cannot be null")
    private SectorDto sector;

    private LocationDto location;

    @NotNull(message = "Skills cannot be null")
    private CompanyDto company;
    private SalaryDto salary;

    @NotNull(message = "Availability cannot be null")
    private AvailabilityDto availability;

    @NotNull(message = "Creation date cannot be null")
    private Instant createdAt;
    @NotNull(message = "Creation date cannot be null")
    @PastOrPresent(message = "Update date must be in the past or present")
    private Instant updatedAt;

    @NotBlank(message = "Created by field is required")
    private String createdBy;

    @NotBlank(message = "Updated by field is required")
    private String updatedBy;

    private int applicationsCount;
}

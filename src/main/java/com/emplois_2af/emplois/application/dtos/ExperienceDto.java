package com.emplois_2af.emplois.application.dtos;

import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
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
public class ExperienceDto {
    private Long id;

    @NotBlank(message = "Company name is required")
    private String company;

    @NotNull(message = "Start date cannot be null")
    @PastOrPresent(message = "Start date must be in the past or present")
    private Instant startDate;

    @PastOrPresent(message = "End date must be in the past or present")
    private Instant endDate;

    @NotBlank(message = "Job title is required")
    private String job;

    @NotBlank(message = "Country is required")
    private CountryDto country;

    @NotNull(message = "Candidate cannot be null")
    private CandidateDto candidate;

    @NotNull(message = "Creation date cannot be null")
    private Instant createdAt;
    @NotNull(message = "Creation date cannot be null")
    @PastOrPresent(message = "Update date must be in the past or present")
    private Instant updatedAt;

    @NotBlank(message = "Created by field is required")
    private String createdBy;

    @NotBlank(message = "Updated by field is required")
    private String updatedBy;
}

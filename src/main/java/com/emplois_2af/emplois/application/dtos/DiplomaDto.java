package com.emplois_2af.emplois.application.dtos;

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
public class DiplomaDto {
    private Long id;

    @NotBlank(message = "Label is required")
    private String label;

    @NotBlank(message = "School name is required")
    private String school;

    @NotBlank(message = "Year of obtaining cannot be null")
    @PastOrPresent(message = "Year of obtaining must be in the past or present")
    private String yearOfObtaining;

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

package com.emplois_2af.emplois.application.dtos;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InterviewDto {
    private Long id;

    @NotBlank(message = "Created by field is required")
    private String name;

    private Instant date;
    @NotNull(message = "Scheduled date cannot be null")
    @Future(message = "Scheduled date must be in the future")
    private Instant scheduledAt;

    @NotNull(message = "Application cannot be null")
    private ApplicationDto application;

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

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
public class DocumentDto {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "File path is required")
    private String path;

    @NotNull(message = "Upload date cannot be null")
    private Instant uploadedAt;

    @NotNull(message = "Owner ID cannot be null")
    private Long ownerId;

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

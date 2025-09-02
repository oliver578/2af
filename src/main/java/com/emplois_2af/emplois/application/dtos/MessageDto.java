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
public class MessageDto {

    private Long id;

    @NotNull(message = "User ID cannot be null")
    private UserDto userId;

    @NotBlank(message = "Content is required")
    private String content;

    @NotNull(message = "Sent date cannot be null")
    private Instant sentAt;

    private Boolean messageRead;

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

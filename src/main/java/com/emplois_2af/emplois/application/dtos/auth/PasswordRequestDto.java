package com.emplois_2af.emplois.application.dtos.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PasswordRequestDto {
    private String email;
    private String code;
    private String password;
}
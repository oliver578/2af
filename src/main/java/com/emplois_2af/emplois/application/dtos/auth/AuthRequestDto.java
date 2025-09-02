package com.emplois_2af.emplois.application.dtos.auth;


import lombok.Data;

@Data
public class AuthRequestDto {
    private String username;
    private String password;
}

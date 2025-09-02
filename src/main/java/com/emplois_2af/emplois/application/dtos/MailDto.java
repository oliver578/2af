package com.emplois_2af.emplois.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MailDto {
    private UserDto user;
    private String subject;
    private DocumentDto document;
    private String message;

}

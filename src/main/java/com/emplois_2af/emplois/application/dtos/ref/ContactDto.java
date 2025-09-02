package com.emplois_2af.emplois.application.dtos.ref;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactDto {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String company;
    private String message;
}

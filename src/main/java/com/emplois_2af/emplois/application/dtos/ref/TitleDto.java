package com.emplois_2af.emplois.application.dtos.ref;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TitleDto {
    private Long id;
    private String name;
    private String sex;
}

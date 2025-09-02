package com.emplois_2af.emplois.application.dtos;

import com.emplois_2af.emplois.application.dtos.ref.AvailabilityDto;
import com.emplois_2af.emplois.application.dtos.ref.LevelDto;
import com.emplois_2af.emplois.application.dtos.ref.ProfessionDto;
import com.emplois_2af.emplois.application.dtos.ref.SalaryDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class CandidateDto extends UserDto {
    private String currentJob;
    private String description;
<<<<<<< HEAD
    private String profession;
=======

    private ProfessionDto profession;
>>>>>>> 71151d8292eca0a43c8c9d777f05f92d343bb307
    private LevelDto level;
    private SalaryDto salary;
    private AvailabilityDto availability;
}

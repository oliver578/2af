package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.SalaryDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Salary;
import org.mapstruct.Mapper;

@Mapper
public interface SalaryMapper extends IMapper<Salary, SalaryDto> {

}

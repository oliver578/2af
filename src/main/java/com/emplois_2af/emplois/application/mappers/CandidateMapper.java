package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.domain.Candidate;
import org.mapstruct.Mapper;

@Mapper
public interface CandidateMapper extends IMapper<Candidate, CandidateDto> {
}

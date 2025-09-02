package com.emplois_2af.emplois.application.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.ProfessionDto;
import com.emplois_2af.emplois.application.services.IService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;


public interface IProfessionService extends IService<ProfessionDto> {

    List<ProfessionDto> findBySectorId(Long sectorId);

    Page<ProfessionDto> searchBySectorId(Long sectorId, CustomPageRequest pageRequest);
}

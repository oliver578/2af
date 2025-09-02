package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.SectorDto;
import com.emplois_2af.emplois.application.dtos.ref.SectorJobCountDTO;
import com.emplois_2af.emplois.application.mappers.JobMapper;
import com.emplois_2af.emplois.application.mappers.ref.SectorMapper;
import com.emplois_2af.emplois.application.services.IService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.infra.repositories.IJobRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ISectorRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@Data
public class SectorJobCountService implements IService<SectorJobCountDTO> {

    @Autowired
    private IJobRepository jobRepository;

    @Autowired
    private ISectorRepository sectorRepository;
    @Autowired
    private JobMapper jobMapper;

    @Autowired
    private SectorMapper sectorMapper;

    @Override
    public List<SectorJobCountDTO> findByUserId(Long id) {
        return null;
    }

    @Override
    public SectorJobCountDTO findById(Long id) {
        return null;
    }

    @Override
    public SectorJobCountDTO create(SectorJobCountDTO sectorJobCountDTO) {
        return null;
    }

    @Override
    public SectorJobCountDTO update(SectorJobCountDTO sectorJobCountDTO) {
        return null;
    }

    @Override
    public boolean delete(Long id) {
        return false;
    }

    @Override
    public List<SectorJobCountDTO> findAll() {
        List<SectorDto> sectors = sectorRepository.findAll().stream().map(sectorMapper::toDto).toList();

        List<SectorJobCountDTO> sectorJobCounts = new ArrayList<>();
        for (SectorDto sector : sectors) {
            int count  = jobRepository.findBySectorIdAndActivatedTrueAndValidatedTrue(sector.getId()).size();
           if(count > 0)  sectorJobCounts.add(SectorJobCountDTO.builder()
                    .count(count)
                    .name(sector.getLabel())
                    .id(sector.getId())
                    .build());

        }
        sectorJobCounts.sort(Comparator.comparing(SectorJobCountDTO::getCount).reversed());
        return sectorJobCounts.subList(0, Math.min(12, sectorJobCounts.size()));
    }




    @Override
    public Page<SectorJobCountDTO> search(CustomPageRequest pageRequest) {
        return null;
    }
}

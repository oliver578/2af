package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.SectorDto;
import com.emplois_2af.emplois.application.mappers.ref.SectorMapper;
import com.emplois_2af.emplois.application.services.ref.ISectorService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Sector;
import com.emplois_2af.emplois.infra.repositories.ref.ISectorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SectorService implements ISectorService {
    @Autowired
    private ISectorRepository sectorRepository;
    @Autowired
    private SectorMapper sectorMapper;


    @Override
    public List<SectorDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public SectorDto findById(Long id) {
        return sectorMapper.toDto(sectorRepository.findById(id).orElseThrow());
    }

    @Override
    public SectorDto create(SectorDto sectorDto) {
        Sector sector = Sector.builder()
                .label(sectorDto.getLabel())
                .build();
        return sectorMapper.toDto(sectorRepository.save(sector));
    }

    @Override
    public SectorDto update(SectorDto sectorDto) {
        Sector sector = sectorRepository.findById(sectorDto.getId()).orElseThrow();
        sector.setLabel(sectorDto.getLabel());
        return sectorMapper.toDto(sectorRepository.save(sector));
    }

    @Override
    public boolean delete(Long id) {
        sectorRepository.deleteById(id);
        return true;
    }

    @Override
    public List<SectorDto> findAll() {
        return sectorRepository.findAll().stream()
                .map(sectorMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<SectorDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return sectorRepository.findAll(pageable).map(sectorMapper::toDto);
    }
}

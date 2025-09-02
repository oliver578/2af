package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.ProfessionDto;
import com.emplois_2af.emplois.application.mappers.ref.ProfessionMapper;
import com.emplois_2af.emplois.application.services.ref.IProfessionService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Profession;
import com.emplois_2af.emplois.domain.ref.Sector;
import com.emplois_2af.emplois.infra.repositories.ref.IProfessionRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ISectorRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
public class ProfessionService implements IProfessionService {
    @Autowired
    private IProfessionRepository professionRepository;
    @Autowired
    private ISectorRepository sectorRepository;
    @Autowired
    private ProfessionMapper professionMapper;

    @Override
    public List<ProfessionDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public ProfessionDto findById(Long id) {
        return professionMapper.toDto(professionRepository.findById(id).orElseThrow());
    }

    @Override
    public ProfessionDto create(ProfessionDto professionDto) {
        Sector sector = professionDto.getSector() != null ? sectorRepository.findById(professionDto.getSector().getId()).orElse(null) : null;
        Profession profession = Profession.builder()
                .label(professionDto.getLabel())
                .sector(sector)
                .build();
        return professionMapper.toDto(professionRepository.save(profession));
    }

    @Override
    public ProfessionDto update(ProfessionDto professionDto) {
        Profession profession = professionRepository.findById(professionDto.getId()).orElseThrow();
        Sector sector = professionDto.getSector() != null ? sectorRepository.findById(professionDto.getSector().getId()).orElse(null) : null;
        profession.setLabel(professionDto.getLabel());
        profession.setSector(sector);
        return professionMapper.toDto(professionRepository.save(profession));
    }

    @Override
    public boolean delete(Long id) {
        professionRepository.deleteById(id);
        return true;
    }

    @Override
    public List<ProfessionDto> findAll() {
        return professionRepository.findAll().stream().map(professionMapper::toDto).toList();
    }

    @Override
    public Page<ProfessionDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return professionRepository.findAll(pageable).map(professionMapper::toDto);
    }

    @Override
    public List<ProfessionDto> findBySectorId(Long sectorId) {
        return professionRepository.findBySectorId(sectorId).stream().map(professionMapper::toDto).toList();
    }

    @Override
    public Page<ProfessionDto> searchBySectorId(Long sectorId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return professionRepository.searchBySectorId(sectorId, pageable).map(professionMapper::toDto);
    }
}

package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.MaritalStatusDto;
import com.emplois_2af.emplois.application.mappers.ref.MaritalStatusMapper;
import com.emplois_2af.emplois.application.services.ref.IMaritalStatusService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.MaritalStatus;
import com.emplois_2af.emplois.infra.repositories.ref.IMaritalStatusRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class MaritalStatusService implements IMaritalStatusService {

    @Autowired
    private IMaritalStatusRepository maritalStatusRepository;
    @Autowired
    private MaritalStatusMapper maritalStatusMapper;

    @Override
    public MaritalStatusDto create(MaritalStatusDto maritalStatusDto) {
        MaritalStatus maritalStatus = MaritalStatus.builder()
                .label(maritalStatusDto.getLabel())
                .build();
        return maritalStatusMapper.toDto(maritalStatusRepository.save(maritalStatus));
    }

    @Override
    public List<MaritalStatusDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public MaritalStatusDto findById(Long id) {
        return maritalStatusMapper.toDto(maritalStatusRepository.findById(id).orElseThrow());
    }

    @Override
    public List<MaritalStatusDto> findAll() {
        return maritalStatusRepository.findAll().stream().map(maritalStatusMapper::toDto).toList();
    }

    @Override
    public Page<MaritalStatusDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return maritalStatusRepository.findAll(pageable).map(maritalStatusMapper::toDto);
    }

    @Override
    public MaritalStatusDto update(MaritalStatusDto maritalStatusDto) {
        MaritalStatus maritalStatus = maritalStatusRepository.findById(maritalStatusDto.getId()).orElseThrow();
        maritalStatus.setLabel(maritalStatusDto.getLabel());
        return maritalStatusMapper.toDto(maritalStatusRepository.save(maritalStatus));
    }

    @Override
    public boolean delete(Long id) {
        maritalStatusRepository.deleteById(id);
        return true;
    }
}

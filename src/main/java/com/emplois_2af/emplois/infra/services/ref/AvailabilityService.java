package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.AvailabilityDto;
import com.emplois_2af.emplois.application.mappers.ref.AvailabilityMapper;
import com.emplois_2af.emplois.application.services.ref.IAvailabilityService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Availability;
import com.emplois_2af.emplois.infra.repositories.ref.IAvailabilityRepository;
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
public class AvailabilityService implements IAvailabilityService {
    @Autowired
    private IAvailabilityRepository availabilityRepository;
    @Autowired
    private AvailabilityMapper availabilityMapper;

    @Override
    public List<AvailabilityDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public AvailabilityDto findById(Long id) {
        return availabilityMapper.toDto(availabilityRepository.findById(id).orElseThrow());
    }

    @Override
    public AvailabilityDto create(AvailabilityDto availabilityDto) {
        Availability availability = Availability.builder()
                .label(availabilityDto.getLabel())
                .build();
        return availabilityMapper.toDto(availabilityRepository.save(availability));
    }

    @Override
    public AvailabilityDto update(AvailabilityDto availabilityDto) {
        Availability availability = availabilityRepository.findById(availabilityDto.getId()).orElseThrow();
        availability.setLabel(availabilityDto.getLabel());
        return availabilityMapper.toDto(availabilityRepository.save(availability));
    }

    @Override
    public boolean delete(Long id) {
        availabilityRepository.deleteById(id);
        return true;
    }

    @Override
    public List<AvailabilityDto> findAll() {
        return availabilityRepository.findAll().stream().map(availabilityMapper::toDto).toList();
    }

    @Override
    public Page<AvailabilityDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return availabilityRepository.findAll(pageable).map(availabilityMapper::toDto);
    }
}

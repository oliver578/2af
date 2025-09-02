package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.LocationDto;
import com.emplois_2af.emplois.application.mappers.ref.LocationMapper;
import com.emplois_2af.emplois.application.services.ref.ILocationService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Country;
import com.emplois_2af.emplois.domain.ref.Location;
import com.emplois_2af.emplois.infra.repositories.ref.ICountryRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ILocationRepository;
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
public class LocationService implements ILocationService {
    @Autowired
    private ILocationRepository locationRepository;
    @Autowired
    private ICountryRepository countryRepository;
    @Autowired
    private LocationMapper locationMapper;

    @Override
    public List<LocationDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public LocationDto findById(Long id) {
        return locationMapper.toDto(locationRepository.findById(id).orElseThrow());
    }

    @Override
    public LocationDto create(LocationDto locationDto) {
        Country country = locationDto.getCountry() != null ? countryRepository.findById(locationDto.getCountry().getId()).orElse(null) : null;
        Location location = Location.builder()
                .country(country)
                .name(locationDto.getName())
                .build();
        return locationMapper.toDto(locationRepository.save(location));
    }

    @Override
    public LocationDto update(LocationDto locationDto) {
        Country country = locationDto.getCountry() != null ? countryRepository.findById(locationDto.getCountry().getId()).orElse(null) : null;
        Location location = locationRepository.findById(locationDto.getId()).orElseThrow();
        location.setCountry(country);
        location.setName(locationDto.getName());
        return locationMapper.toDto(locationRepository.save(location));
    }

    @Override
    public boolean delete(Long id) {
        locationRepository.deleteById(id);
        return true;
    }

    @Override
    public List<LocationDto> findAll() {
        return locationRepository.findAll().stream().map(locationMapper::toDto).toList();
    }

    @Override
    public Page<LocationDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return locationRepository.findAll(pageable).map(locationMapper::toDto);
    }
}

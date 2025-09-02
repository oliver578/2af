package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.mappers.ref.CountryMapper;
import com.emplois_2af.emplois.application.services.ref.ICountryService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Country;
import com.emplois_2af.emplois.infra.repositories.ref.ICountryRepository;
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
public class CountryService implements ICountryService {
    @Autowired
    private ICountryRepository countryRepository;
    @Autowired
    private CountryMapper countryMapper;

    @Override
    public List<CountryDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public CountryDto findById(Long id) {
        return countryMapper.toDto(countryRepository.findById(id).orElseThrow());
    }

    @Override
    public CountryDto create(CountryDto countryDto) {
        Country country = Country.builder()
                .label(countryDto.getLabel())
                .build();
        return countryMapper.toDto(countryRepository.save(country));
    }

    @Override
    public CountryDto update(CountryDto countryDto) {
        Country country = countryRepository.findById(countryDto.getId()).orElseThrow();
        country.setLabel(countryDto.getLabel());
        return countryMapper.toDto(countryRepository.save(country));
    }

    @Override
    public boolean delete(Long id) {
        countryRepository.deleteById(id);
        return true;
    }

    @Override
    public List<CountryDto> findAll() {
        return countryRepository.findAll().stream().map(countryMapper::toDto).toList();
    }

    @Override
    public Page<CountryDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return countryRepository.findAll(pageable).map(countryMapper::toDto);
    }
}

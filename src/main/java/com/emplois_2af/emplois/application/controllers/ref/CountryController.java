package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.services.ref.ICountryService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/countries")
public class CountryController {

    @Autowired
    private ICountryService countryService;

    @PostMapping
    public CountryDto create(@RequestParam("label") String label) {
        CountryDto countryDto = CountryDto.builder()
                .label(label)
                .build();
        return countryService.create(countryDto);
    }

    @GetMapping("/{id}/show")
    public CountryDto findById(@PathVariable Long id) {
        return countryService.findById(id);
    }

    @GetMapping
    public List<CountryDto> findAll() {
        return countryService.findAll();
    }

    @GetMapping("/search")
    public Page<CountryDto> search(CustomPageRequest pageRequest) {
        return countryService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public CountryDto update(@PathVariable Long id, @RequestParam("label") String label) {
        CountryDto countryDto = countryService.findById(id);
        countryDto.setLabel(label);
        return countryService.update(countryDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return countryService.delete(id);
    }
}

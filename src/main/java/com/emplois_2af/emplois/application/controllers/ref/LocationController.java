package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.dtos.ref.LocationDto;
import com.emplois_2af.emplois.application.services.ref.ICountryService;
import com.emplois_2af.emplois.application.services.ref.ILocationService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/locations")
public class LocationController {

    @Autowired
    private ILocationService locationService;
    @Autowired
    private ICountryService countryService;

    @PostMapping
    public LocationDto create(
            @RequestParam("country") Long countryId,
            @RequestParam("name") String name
    ) {
        CountryDto country = CountryDto.builder().id(countryId).build();
        LocationDto locationDto = LocationDto.builder()
                .name(name)
                .country(country)
                .build();
        return locationService.create(locationDto);
    }

    @GetMapping("/{id}/show")
    public LocationDto findById(@PathVariable Long id) {
        return locationService.findById(id);
    }

    @GetMapping
    public List<LocationDto> findAll() {
        return locationService.findAll();
    }

    @GetMapping("/search")
    public Page<LocationDto> search(CustomPageRequest pageRequest) {
        return locationService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public LocationDto update(
            @PathVariable Long id,
            @RequestParam("country") Long countryId,
            @RequestParam("name") String name
    ) {
        CountryDto country = CountryDto.builder().id(countryId).build();

        LocationDto locationDto = locationService.findById(id);
        locationDto.setCountry(country);
        locationDto.setName(name);
        return locationService.update(locationDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return locationService.delete(id);
    }
}

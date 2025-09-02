package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.AvailabilityDto;
import com.emplois_2af.emplois.application.services.ref.IAvailabilityService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/availabilities")
public class AvailabilityController {

    @Autowired
    private IAvailabilityService availabilityService;

    @PostMapping
    public AvailabilityDto create(@RequestParam("label") String label) {
        AvailabilityDto availabilityDto = AvailabilityDto.builder()
                .label(label)
                .build();
        return availabilityService.create(availabilityDto);
    }

    @GetMapping("/{id}/show")
    public AvailabilityDto findById(@PathVariable Long id) {
        return availabilityService.findById(id);
    }

    @GetMapping
    public List<AvailabilityDto> findAll() {
        return availabilityService.findAll();
    }

    @GetMapping("/search")
    public Page<AvailabilityDto> search(CustomPageRequest pageRequest) {
        return availabilityService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public AvailabilityDto update(@PathVariable Long id, @RequestParam("label") String label) {
        AvailabilityDto availabilityDto = availabilityService.findById(id);
        availabilityDto.setLabel(label);
        return availabilityService.update(availabilityDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return availabilityService.delete(id);
    }
}

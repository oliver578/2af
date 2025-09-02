package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.MaritalStatusDto;
import com.emplois_2af.emplois.application.services.ref.IMaritalStatusService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/marital-statuses")
public class MaritalStatusController {

    @Autowired
    private IMaritalStatusService maritalStatusService;

    @PostMapping
    public MaritalStatusDto create(@RequestParam("label") String label) {
        MaritalStatusDto maritalStatusDto = MaritalStatusDto.builder()
                .label(label)
                .build();
        return maritalStatusService.create(maritalStatusDto);
    }

    @GetMapping("/{id}/show")
    public MaritalStatusDto findById(@PathVariable Long id) {
        return maritalStatusService.findById(id);
    }

    @GetMapping
    public List<MaritalStatusDto> findAll() {
        return maritalStatusService.findAll();
    }

    @GetMapping("/search")
    public Page<MaritalStatusDto> search(CustomPageRequest pageRequest) {
        return maritalStatusService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public MaritalStatusDto update(@PathVariable Long id, @RequestParam("label") String label) {
        MaritalStatusDto maritalStatusDto = maritalStatusService.findById(id);
        maritalStatusDto.setLabel(label);
        return maritalStatusService.update(maritalStatusDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return maritalStatusService.delete(id);
    }
}

package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.ProfessionDto;
import com.emplois_2af.emplois.application.dtos.ref.SectorDto;
import com.emplois_2af.emplois.application.services.ref.IProfessionService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/professions")
public class ProfessionController {

    @Autowired
    private IProfessionService professionService;

    @PostMapping
    public ProfessionDto create(@RequestParam("label") String label, @RequestParam("sectorId") Long sectorId) {
        ProfessionDto professionDto = ProfessionDto.builder()
                .label(label)
                .sector(SectorDto.builder().id(sectorId).build())
                .build();
        return professionService.create(professionDto);
    }

    @GetMapping("/{id}/show")
    public ProfessionDto findById(@PathVariable Long id) {
        return professionService.findById(id);
    }

    @GetMapping
    public List<ProfessionDto> findAll() {
        return professionService.findAll();
    }

    @GetMapping("/search")
    public Page<ProfessionDto> search(CustomPageRequest pageRequest) {
        return professionService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public ProfessionDto update(@PathVariable Long id, @RequestParam("label") String label, @RequestParam("sectorId") Long sectorId) {
        ProfessionDto professionDto = professionService.findById(id);
        professionDto.setLabel(label);
        professionDto.setSector(SectorDto.builder().id(sectorId).build());
        return professionService.update(professionDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return professionService.delete(id);
    }

    @GetMapping("{sectorId}/sector")
    public List<ProfessionDto> findBySectorId(@PathVariable Long sectorId) {
        return professionService.findBySectorId(sectorId);
    }

    @GetMapping("/search/{sectorId}/sector")
    public Page<ProfessionDto> searchBySectorId(@PathVariable Long sectorId, CustomPageRequest pageRequest) {
        return professionService.searchBySectorId(sectorId, pageRequest);
    }

}

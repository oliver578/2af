package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.SectorDto;
import com.emplois_2af.emplois.application.dtos.ref.SectorJobCountDTO;
import com.emplois_2af.emplois.application.services.IService;
import com.emplois_2af.emplois.application.services.ref.ISectorService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/sectors")
public class SectorController {

    @Autowired
    private ISectorService sectorService;
    @Autowired
    private IService<SectorJobCountDTO> sectorJobCountService;

    @PostMapping
    public SectorDto create(@RequestParam("label") String label) {
        SectorDto sectorDto = SectorDto.builder()
                .label(label)
                .build();
        return sectorService.create(sectorDto);
    }

    @GetMapping("/{id}/show")
    public SectorDto findById(@PathVariable Long id) {
        return sectorService.findById(id);
    }

    @GetMapping
    public List<SectorDto> findAll() {
        return sectorService.findAll();
    }


    @GetMapping("/job-count")
    public List<SectorJobCountDTO> getSectorJobCounts() {
        return sectorJobCountService.findAll();
    }


    @GetMapping("/search")
    public Page<SectorDto> search(CustomPageRequest pageRequest) {
        return sectorService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public SectorDto update(@PathVariable Long id, @RequestParam("label") String label) {
        SectorDto sectorDto = sectorService.findById(id);
        sectorDto.setLabel(label);
        return sectorService.update(sectorDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sectorService.delete(id);
    }
}

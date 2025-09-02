package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.LevelDto;
import com.emplois_2af.emplois.application.services.ref.ILevelService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/levels")
public class LevelController {

    @Autowired
    private ILevelService levelService;

    @PostMapping
    public LevelDto create(@RequestParam("label") String label) {
        LevelDto levelDto = LevelDto.builder()
                .label(label)
                .build();
        return levelService.create(levelDto);
    }

    @GetMapping("/{id}/show")
    public LevelDto findById(@PathVariable Long id) {
        return levelService.findById(id);
    }

    @GetMapping
    public List<LevelDto> findAll() {
        return levelService.findAll();
    }

    @GetMapping("/search")
    public Page<LevelDto> search(CustomPageRequest pageRequest) {
        return levelService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public LevelDto update(@PathVariable Long id, @RequestParam("label") String label) {
        LevelDto levelDto = levelService.findById(id);
        levelDto.setLabel(label);
        return levelService.update(levelDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return levelService.delete(id);
    }
}

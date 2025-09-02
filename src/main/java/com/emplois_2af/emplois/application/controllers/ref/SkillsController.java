package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.SkillsDto;
import com.emplois_2af.emplois.application.services.ref.ISkillsService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/skills")
public class SkillsController {

    @Autowired
    private ISkillsService skillsService;
    @Autowired
    private ICandidateRepository candidateRepository;

    @PostMapping
    public SkillsDto create(@RequestParam("label") String label
    ) {
        SkillsDto skillsDto = SkillsDto.builder()
                .label(label)
                .build();
        return skillsService.create(skillsDto);
    }

    @GetMapping("/{id}/show")
    public SkillsDto findById(@PathVariable Long id) {
        return skillsService.findById(id);
    }

    @GetMapping
    public List<SkillsDto> findAll() {
        return skillsService.findAll();
    }

    @PutMapping("/{id}")
    public SkillsDto update(@PathVariable Long id, @RequestParam("label") String label) {
        SkillsDto skillsDto = skillsService.findById(id);
        skillsDto.setLabel(label);
        return skillsService.update(skillsDto);
    }

    @GetMapping("/search")
    public Page<SkillsDto> search(CustomPageRequest pageRequest) {
        return skillsService.search(pageRequest);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return skillsService.delete(id);
    }
}

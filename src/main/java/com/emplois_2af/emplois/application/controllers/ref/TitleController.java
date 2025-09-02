package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.TitleDto;
import com.emplois_2af.emplois.application.services.ref.ITitleService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/titles")
public class TitleController {

    @Autowired
    private ITitleService titleService;

    @PostMapping
    public TitleDto create(@RequestParam("name") String name, @RequestParam("sex") String sex) {
        TitleDto titleDto = TitleDto.builder()
                .name(name)
                .sex(sex)
                .build();
        return titleService.create(titleDto);
    }

    @GetMapping("/{id}/show")
    public TitleDto findById(@PathVariable Long id) {
        return titleService.findById(id);
    }

    @GetMapping
    public List<TitleDto> findAll() {
        return titleService.findAll();
    }

    @GetMapping("/search")
    public Page<TitleDto> search(CustomPageRequest pageRequest) {
        return titleService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public TitleDto update(@PathVariable Long id, @RequestParam("name") String name, @RequestParam("sex") String sex) {
        TitleDto titleDto = titleService.findById(id);
        titleDto.setName(name);
        titleDto.setSex(sex);
        return titleService.update(titleDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return titleService.delete(id);
    }
}

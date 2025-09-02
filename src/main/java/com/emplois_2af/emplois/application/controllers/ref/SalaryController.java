package com.emplois_2af.emplois.application.controllers.ref;

import com.emplois_2af.emplois.application.dtos.ref.SalaryDto;
import com.emplois_2af.emplois.application.services.ref.ISalaryService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/salaries")
public class SalaryController {

    @Autowired
    private ISalaryService salaryService;

    @PostMapping
    public SalaryDto create(@RequestParam("label") String label) {
        SalaryDto salaryDto = SalaryDto.builder()
                .label(label)
                .build();
        return salaryService.create(salaryDto);
    }

    @GetMapping("/{id}/show")
    public SalaryDto findById(@PathVariable Long id) {
        return salaryService.findById(id);
    }

    @GetMapping
    public List<SalaryDto> findAll() {
        return salaryService.findAll();
    }

    @GetMapping("/search")
    public Page<SalaryDto> search(CustomPageRequest pageRequest) {
        return salaryService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public SalaryDto update(@PathVariable Long id, @RequestParam("label") String label) {
        SalaryDto salaryDto = salaryService.findById(id);
        salaryDto.setLabel(label);
        return salaryService.update(salaryDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return salaryService.delete(id);
    }
}

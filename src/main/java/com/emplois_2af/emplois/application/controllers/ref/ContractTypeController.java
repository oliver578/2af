package com.emplois_2af.emplois.application.controllers.ref;


import com.emplois_2af.emplois.application.dtos.ref.ContractTypeDto;
import com.emplois_2af.emplois.application.services.ref.IContractTypeService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contract-types")
@Data
public class ContractTypeController {

    @Autowired
    private IContractTypeService contractTypeService;

    @PostMapping
    public ContractTypeDto create(@RequestParam("label") String label) {
        ContractTypeDto contractTypeDto = ContractTypeDto.builder()
                .label(label)
                .build();
        return contractTypeService.create(contractTypeDto);
    }

    @GetMapping("/search")
    public Page<ContractTypeDto> search(CustomPageRequest pageRequest) {
        return contractTypeService.search(pageRequest);
    }

    @GetMapping("/{id}/show")
    public ContractTypeDto findById(@PathVariable Long id) {
        return contractTypeService.findById(id);
    }

    @GetMapping
    public List<ContractTypeDto> findAll() {
        return contractTypeService.findAll();
    }

    @PutMapping("/{id}")
    public ContractTypeDto update(@PathVariable Long id, @RequestParam("label") String label) {
        ContractTypeDto contractTypeDto = contractTypeService.findById(id);
        contractTypeDto.setLabel(label);
        return contractTypeService.update(contractTypeDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return contractTypeService.delete(id);
    }
}

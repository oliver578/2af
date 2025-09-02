package com.emplois_2af.emplois.infra.services.ref;


import com.emplois_2af.emplois.application.dtos.ref.ContractTypeDto;
import com.emplois_2af.emplois.application.mappers.ref.ContractTypeMapper;
import com.emplois_2af.emplois.application.services.ref.IContractTypeService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.ContractType;
import com.emplois_2af.emplois.infra.repositories.ref.IContractTypeRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
public class ContractTypeService implements IContractTypeService {

    @Autowired
    private IContractTypeRepository contractTypeRepository;

    @Autowired
    private ContractTypeMapper contractTypeMapper;

    @Override
    public ContractTypeDto create(ContractTypeDto contractTypeDto) {
        ContractType contractType = ContractType.builder()
                .label(contractTypeDto.getLabel())
                .build();
        return contractTypeMapper.toDto(contractTypeRepository.save(contractType));
    }

    @Override
    public List<ContractTypeDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public ContractTypeDto findById(Long id) {
        return contractTypeMapper.toDto(contractTypeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ContractType not found with id: " + id)));
    }

    @Override
    public List<ContractTypeDto> findAll() {
        return contractTypeRepository.findAll().stream().map(contractTypeMapper::toDto).toList();
    }

    @Override
    public Page<ContractTypeDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return contractTypeRepository.findAll(pageable).map(contractTypeMapper::toDto);
    }

    @Override
    public ContractTypeDto update(ContractTypeDto contractTypeDto) {
        ContractType contractType = contractTypeRepository.findById(contractTypeDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("ContractType not found with id: " + contractTypeDto.getId()));

        contractType.setLabel(contractTypeDto.getLabel());

        return contractTypeMapper.toDto(contractTypeRepository.save(contractType));
    }

    @Override
    public boolean delete(Long id) {
        contractTypeRepository.deleteById(id);
        return true;
    }
}

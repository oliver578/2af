package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.ref.SalaryDto;
import com.emplois_2af.emplois.application.mappers.ref.SalaryMapper;
import com.emplois_2af.emplois.application.services.ref.ISalaryService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Salary;
import com.emplois_2af.emplois.infra.repositories.ref.ISalaryRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class SalaryService implements ISalaryService {
    @Autowired
    private ISalaryRepository salaryRepository;
    @Autowired
    private SalaryMapper salaryMapper;

    @Override
    public List<SalaryDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public SalaryDto findById(Long id) {
        return salaryMapper.toDto(salaryRepository.findById(id).orElseThrow());
    }

    @Override
    public SalaryDto create(SalaryDto salaryDto) {
        Salary salary = Salary.builder()
                .label(salaryDto.getLabel())
                .build();
        return salaryMapper.toDto(salaryRepository.save(salary));
    }

    @Override
    public SalaryDto update(SalaryDto salaryDto) {
        Salary salary = salaryRepository.findById(salaryDto.getId()).orElseThrow();
        salary.setLabel(salaryDto.getLabel());
        return salaryMapper.toDto(salaryRepository.save(salary));
    }

    @Override
    public boolean delete(Long id) {
        salaryRepository.deleteById(id);
        return true;
    }

    @Override
    public List<SalaryDto> findAll() {
        return salaryRepository.findAll().stream().map(salaryMapper::toDto).toList();
    }

    @Override
    public Page<SalaryDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return salaryRepository.findAll(pageable).map(salaryMapper::toDto);
    }
}

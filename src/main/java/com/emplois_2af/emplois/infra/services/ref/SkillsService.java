package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.SkillsDto;
import com.emplois_2af.emplois.application.mappers.ref.SkillsMapper;
import com.emplois_2af.emplois.application.services.ref.ISkillsService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Skills;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ISkillsRepository;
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
public class SkillsService implements ISkillsService {
    @Autowired
    private ISkillsRepository skillsRepository;
    @Autowired
    private ICandidateRepository candidateRepository;
    @Autowired
    private SkillsMapper skillsMapper;

    @Override
    public List<SkillsDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public SkillsDto findById(Long id) {
        return skillsMapper.toDto(skillsRepository.findById(id).orElseThrow());
    }

    @Override
    public SkillsDto create(SkillsDto skillsDto) {

        Skills skills = Skills.builder()
                .label(skillsDto.getLabel())
                .build();
        return skillsMapper.toDto(skillsRepository.save(skills));
    }

    @Override
    public SkillsDto update(SkillsDto skillsDto) {
        Skills skills = skillsRepository.findById(skillsDto.getId()).orElseThrow();
        skills.setLabel(skillsDto.getLabel());
        return skillsMapper.toDto(skillsRepository.save(skills));
    }

    @Override
    public boolean delete(Long id) {
        skillsRepository.deleteById(id);
        return true;
    }

    @Override
    public List<SkillsDto> findAll() {
        return skillsRepository.findAll().stream().map(skillsMapper::toDto).toList();
    }

    @Override
    public Page<SkillsDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return skillsRepository.findAll(pageable).map(skillsMapper::toDto);
    }
}

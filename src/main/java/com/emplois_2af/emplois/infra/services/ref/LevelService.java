package com.emplois_2af.emplois.infra.services.ref;


import com.emplois_2af.emplois.application.dtos.ref.LevelDto;
import com.emplois_2af.emplois.application.mappers.ref.LevelMapper;
import com.emplois_2af.emplois.application.services.ref.ILevelService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Level;
import com.emplois_2af.emplois.infra.repositories.ref.ILevelRepository;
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
public class LevelService implements ILevelService {
    @Autowired
    private ILevelRepository levelRepository;
    @Autowired
    private LevelMapper levelMapper;

    @Override
    public List<LevelDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public LevelDto findById(Long id) {
        return levelMapper.toDto(levelRepository.findById(id).orElseThrow());
    }

    @Override
    public LevelDto create(LevelDto levelDto) {
        Level level = Level.builder()
                .label(levelDto.getLabel())
                .build();
        return levelMapper.toDto(levelRepository.save(level));
    }

    @Override
    public LevelDto update(LevelDto levelDto) {
        Level level = levelRepository.findById(levelDto.getId()).orElseThrow();
        level.setLabel(levelDto.getLabel());
        return levelMapper.toDto(levelRepository.save(level));
    }

    @Override
    public boolean delete(Long id) {
        levelRepository.deleteById(id);
        return true;
    }

    @Override
    public List<LevelDto> findAll() {
        return levelRepository.findAll().stream().map(levelMapper::toDto).toList();
    }

    @Override
    public Page<LevelDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return levelRepository.findAll(pageable).map(levelMapper::toDto);
    }
}

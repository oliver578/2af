package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.TitleDto;
import com.emplois_2af.emplois.application.mappers.ref.TitleMapper;
import com.emplois_2af.emplois.application.services.ref.ITitleService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Title;
import com.emplois_2af.emplois.infra.repositories.ref.ITitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TitleService implements ITitleService {
    @Autowired
    private ITitleRepository titleRepository;
    @Autowired
    private TitleMapper titleMapper;

    @Override
    public List<TitleDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public TitleDto findById(Long id) {
        return titleMapper.toDto(titleRepository.findById(id).orElseThrow());
    }

    @Override
    public TitleDto create(TitleDto titleDto) {
        Title title = Title.builder()
                .name(titleDto.getName())
                .sex(titleDto.getSex())
                .build();
        return titleMapper.toDto(titleRepository.save(title));
    }

    @Override
    public TitleDto update(TitleDto titleDto) {
        Title title = titleRepository.findById(titleDto.getId()).orElseThrow();
        title.setName(titleDto.getName());
        title.setSex(titleDto.getSex());
        return titleMapper.toDto(titleRepository.save(title));
    }

    @Override
    public boolean delete(Long id) {
        titleRepository.deleteById(id);
        return true;
    }

    @Override
    public List<TitleDto> findAll() {
        return titleRepository.findAll().stream().map(titleMapper::toDto).toList();
    }


    @Override
    public Page<TitleDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return titleRepository.findAll(pageable).map(titleMapper::toDto);
    }
}

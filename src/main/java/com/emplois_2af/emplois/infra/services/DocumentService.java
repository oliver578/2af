package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.application.mappers.DocumentMapper;
import com.emplois_2af.emplois.application.services.IDocumentService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Document;
import com.emplois_2af.emplois.infra.repositories.IDocumentRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@Data
public class DocumentService implements IDocumentService {

    @Autowired
    private IDocumentRepository documentRepository;

    @Autowired
    private DocumentMapper documentMapper;

    @Override
    public DocumentDto create(DocumentDto documentDto) {
        Document document = Document.builder()
                .name(documentDto.getTitle())
                .path(documentDto.getPath())
                .createdAt(Instant.now())
                .createdBy("")
                .ownerId(documentDto.getOwnerId())
                .createdAt(Instant.now())
                .createdBy("ADMIN")
                .build();
        return documentMapper.toDto(documentRepository.save(document));
    }

    @Override
    public List<DocumentDto> findAll() {
        return documentRepository.findAll().stream().map(documentMapper::toDto).toList();
    }

    @Override
    public Page<DocumentDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return documentRepository.findAll(pageable).map(documentMapper::toDto);
    }

    @Override
    public List<DocumentDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public DocumentDto findById(Long id) {
        return documentMapper.toDto(documentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + id)));
    }

    @Override
    public DocumentDto update(DocumentDto documentDto) {
        Document document = documentRepository.findById(documentDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + documentDto.getId()));

        document.setUpdatedAt(Instant.now());
        document.setUpdatedBy("ADMIN");
        document.setUpdatedAt(Instant.now());
        document.setOwnerId(documentDto.getOwnerId());

        return documentMapper.toDto(documentRepository.save(document));
    }

    @Override
    public boolean delete(Long id) {
        documentRepository.deleteById(id);
        return true;
    }


}

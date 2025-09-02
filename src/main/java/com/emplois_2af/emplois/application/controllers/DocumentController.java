package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.application.services.IDocumentService;
import com.emplois_2af.emplois.application.services.IFileService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/documents")
@Data
public class DocumentController {

    @Autowired
    private IDocumentService documentService;
    @Autowired
    private IFileService fileService;

    @GetMapping("/hello")
    private String sayHello() {
        return "Hello world";
    }

    @PostMapping
    public DocumentDto create(
            @RequestParam("title") String title,
            @RequestParam("filePath") String filePath,
            @RequestParam("ownerId") Long ownerId
    ) {
        DocumentDto documentDto = DocumentDto.builder()
                .title(title)
                .path(filePath)
                .uploadedAt(Instant.now())
                .ownerId(ownerId)
                .build();
        return documentService.create(documentDto);
    }

    @GetMapping("/search")
    public Page<DocumentDto> search(CustomPageRequest pageRequest) {
        return documentService.search(pageRequest);
    }

    @GetMapping("/{id}/show")
    public DocumentDto findById(@PathVariable Long id) {
        return documentService.findById(id);
    }


    @GetMapping
    public List<DocumentDto> findAll() {
        return documentService.findAll();
    }

    @PutMapping("/{id}")
    public DocumentDto update(
            @PathVariable Long id,
            @RequestParam("title") String title,
            @RequestParam("filePath") String filePath,
            @RequestParam("ownerId") Long ownerId
    ) {
        DocumentDto documentDto = documentService.findById(id);
        documentDto.setTitle(title);
        documentDto.setPath(filePath);
        documentDto.setOwnerId(ownerId);
        return documentService.update(documentDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return documentService.delete(id);
    }

    @GetMapping("/{id}/get")
    public ResponseEntity<Resource> getFile(@PathVariable Long id) {
        System.out.println("getFile called with id: " + id);
        return fileService.loadFile(id);
    }
}

package com.emplois_2af.emplois.application.services;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface IFileService {

    String storeFile(String folder, MultipartFile file);

    ResponseEntity<Resource> loadFile(Long documentId);
}

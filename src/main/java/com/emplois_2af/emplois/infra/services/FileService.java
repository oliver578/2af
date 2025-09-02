package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.application.services.IDocumentService;
import com.emplois_2af.emplois.application.services.IFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class FileService implements IFileService {

    @Value("${file.upload-dir}")
    private Path rootLocation;

    @Autowired
    private IDocumentService documentService;

    public String storeFile(String folder, MultipartFile file) {
        try {
            Files.createDirectories(this.rootLocation);
            // Vérifier si le fichier est vide
            if (file.isEmpty()) {
                throw new RuntimeException("Le fichier est vide !");
            }

            // Générer un nom de fichier unique
            String originalFilename = file.getOriginalFilename();
            String safeFileName = (originalFilename != null) ? originalFilename.replaceAll("[^a-zA-Z0-9\\.\\-]", "_") : "file";
            String uniqueFileName = UUID.randomUUID().toString() + "_" + safeFileName;

            // Construire le chemin du dossier
            Path jobDir = this.rootLocation.resolve(folder).normalize();
            Files.createDirectories(jobDir); // Crée le dossier s'il n'existe pas

            // Construire le chemin complet du fichier
            Path targetLocation = jobDir.resolve(uniqueFileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            return folder + "/" + uniqueFileName; // Retourne le chemin relatif
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors du stockage du fichier: " + e.getMessage(), e);
        }
    }

    public ResponseEntity<Resource> loadFile(Long id) {
        // Extensions d'images supportées
        List<String> IMAGE_EXTENSIONS = List.of("jpg", "jpeg", "png", "gif", "bmp", "webp");

        try {
            DocumentDto document = documentService.findById(id);
            Path filePath = Paths.get(rootLocation.toUri()).toAbsolutePath().normalize().resolve(document.getPath()).normalize();
            String filename = filePath.getFileName().toString();
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }

            // Détecter le type de fichier
            String contentType = Files.probeContentType(filePath);
            boolean isImage = contentType != null && IMAGE_EXTENSIONS.stream().anyMatch(filename.toLowerCase()::endsWith);

            if (isImage) {
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"") // Affichage direct
                        .body(resource);
            } else {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_OCTET_STREAM)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"") // Téléchargement
                        .body(resource);
            }

        } catch (MalformedURLException e) {
            throw new RuntimeException("Erreur lors du chargement du fichier", e);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}

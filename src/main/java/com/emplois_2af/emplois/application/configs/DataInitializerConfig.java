package com.emplois_2af.emplois.application.configs;

import com.emplois_2af.emplois.domain.ref.Profession;
import com.emplois_2af.emplois.infra.repositories.ref.IProfessionRepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializerConfig {
    private static final Logger logger = LoggerFactory.getLogger(DataInitializerConfig.class); // Correction ici
    private static final List<String> PROFESSIONS = List.of();

    private final IProfessionRepository professionRepository;

    public DataInitializerConfig(IProfessionRepository professionRepository) { // Correction ici
        this.professionRepository = professionRepository;
    }

    @PostConstruct
    public void initializeProfessions() {
        PROFESSIONS.forEach(this::saveProfession);
    }

    private void saveProfession(String label) {

        Profession profession = new Profession();
        profession.setLabel(label);
        professionRepository.save(profession);
        logger.info("Profession saved: {}", label);

    }
}

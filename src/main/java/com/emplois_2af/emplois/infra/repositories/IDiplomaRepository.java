package com.emplois_2af.emplois.infra.repositories;

import com.emplois_2af.emplois.domain.Diploma;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IDiplomaRepository extends JpaRepository<Diploma, Long> {
    List<Diploma> findByCandidateId(Long candidateId);

    Page<Diploma> findByCandidateId(Long candidateId, Pageable pageable);

}

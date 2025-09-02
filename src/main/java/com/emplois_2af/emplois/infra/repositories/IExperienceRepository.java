package com.emplois_2af.emplois.infra.repositories;


import com.emplois_2af.emplois.domain.Experience;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByCandidateId(Long candidateId);

    Page<Experience> findByCandidateId(Long candidateId, Pageable pageable);
}

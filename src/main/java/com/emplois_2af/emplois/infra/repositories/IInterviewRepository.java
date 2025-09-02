package com.emplois_2af.emplois.infra.repositories;

import com.emplois_2af.emplois.domain.Interview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IInterviewRepository extends JpaRepository<Interview, Long> {

    List<Interview> findByApplicationId(Long applicationId);

    Page<Interview> findByApplicationId(Long applicationId, Pageable pageable);

}

package com.emplois_2af.emplois.infra.repositories.ref;

import com.emplois_2af.emplois.domain.ref.Profession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IProfessionRepository extends JpaRepository<Profession, Long> {

    List<Profession> findBySectorId(Long sectorId);

    Page<Profession> searchBySectorId(Long sectorId, Pageable pageable);
}

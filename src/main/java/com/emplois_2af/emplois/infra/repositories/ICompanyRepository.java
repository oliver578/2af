package com.emplois_2af.emplois.infra.repositories;


import com.emplois_2af.emplois.domain.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByEmail(String email);
}

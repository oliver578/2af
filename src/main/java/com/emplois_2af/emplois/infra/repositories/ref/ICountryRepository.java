package com.emplois_2af.emplois.infra.repositories.ref;

import com.emplois_2af.emplois.domain.ref.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICountryRepository extends JpaRepository<Country, Long> {
}

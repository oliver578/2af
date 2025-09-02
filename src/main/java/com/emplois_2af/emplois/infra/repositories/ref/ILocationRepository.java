package com.emplois_2af.emplois.infra.repositories.ref;


import com.emplois_2af.emplois.domain.ref.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ILocationRepository extends JpaRepository<Location, Long> {

}

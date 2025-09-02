package com.emplois_2af.emplois.infra.repositories;


import com.emplois_2af.emplois.domain.ParamSite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IParamSiteRepository extends JpaRepository<ParamSite, Long> {

}

package com.emplois_2af.emplois.infra.repositories.ref;

import com.emplois_2af.emplois.domain.ref.ContractType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IContractTypeRepository extends JpaRepository<ContractType, Long> {
}

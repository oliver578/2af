package com.emplois_2af.emplois.infra.repositories;

import com.emplois_2af.emplois.domain.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDocumentRepository extends JpaRepository<Document, Long> {

}

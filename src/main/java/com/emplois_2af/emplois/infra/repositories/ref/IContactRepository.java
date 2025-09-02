package com.emplois_2af.emplois.infra.repositories.ref;

import com.emplois_2af.emplois.domain.ref.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IContactRepository extends JpaRepository<Contact, Long> {

}

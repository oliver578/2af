package com.emplois_2af.emplois.infra.repositories;

import com.emplois_2af.emplois.domain.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByUserId(Long userId);

    Page<Message> findByUserId(Long userId, Pageable pageable);
}

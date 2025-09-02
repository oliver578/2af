package com.emplois_2af.emplois.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Instant appliedAt;

    private boolean shortListed;
    private boolean rejected;
    private boolean interviewed;
    private boolean accepted;


    private Instant createdAt;
    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;


    @ManyToOne
    private Job job;
    @ManyToOne
    private Candidate candidate;
}

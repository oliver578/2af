package com.emplois_2af.emplois.domain;

import com.emplois_2af.emplois.domain.ref.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private boolean validated;
    private boolean activated;
    private Instant publishedAt;
    @Lob
    private String description;
    private int view;
    private int postNumber;
    private int experienceYear;
    private Instant limitDate;
    private String skills;

    private Instant createdAt;
    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;
    @ManyToOne
    private Location location;
    @ManyToOne
    private Salary salary;
    @ManyToOne
    private ContractType contractType;
    @ManyToOne
    private Document document;
    private String profession;
    @ManyToOne
    private Sector sector;
    @ManyToOne
    private Level level;
    @ManyToOne
    private Availability availability;
    @ManyToOne
    private Company company;
}

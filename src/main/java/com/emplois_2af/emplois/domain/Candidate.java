package com.emplois_2af.emplois.domain;

import com.emplois_2af.emplois.domain.ref.Availability;
import com.emplois_2af.emplois.domain.ref.Level;
import com.emplois_2af.emplois.domain.ref.Profession;
import com.emplois_2af.emplois.domain.ref.Salary;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@DiscriminatorValue("CANDIDATE")
public class Candidate extends User {
    private String currentJob;
    private String description;
    private String profession;
    @ManyToOne
    private Level level;
    @ManyToOne
    private Salary salary;
    @ManyToOne
    private Availability availability;

}

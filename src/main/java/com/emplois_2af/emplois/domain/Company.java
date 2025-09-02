package com.emplois_2af.emplois.domain;

import com.emplois_2af.emplois.domain.ref.Sector;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@DiscriminatorValue("COMPANY")
public class Company extends User {
    private String name;
    private String taxIdentificationNumber;
    private String website;
    @ManyToOne
    private Sector sector;



}
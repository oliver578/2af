package com.emplois_2af.emplois.domain;

import com.emplois_2af.emplois.domain.ref.Country;
import com.emplois_2af.emplois.domain.ref.Location;
import com.emplois_2af.emplois.domain.ref.MaritalStatus;
import com.emplois_2af.emplois.domain.ref.Title;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstname;

    private String facebook;
    private String linkedin;
    private String twitter;
    private String pinterest;

    private String lastname;
    private String address;
    private String username;

    private String email;
    private String password;
    private Instant codeExpiration;

    private String facebook;
    private String linkedin;
    private String twitter;
    private String pinterest;

    private boolean enabled;

    private String verificationCode;
    private String resetPasswordCode;

    private String phone;

    private Instant dateOfBirth;

    private Instant emailVerifiedAt;
    private Instant lastLogin;

    private Long avatarId;
    private Long coverId;

    private String location;
    private String locale;

    private Instant createdAt;
    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;

    private Long smsVerificationCode;
    private boolean emailVerified;

    private int roleId;

    @ManyToOne
    private MaritalStatus maritalStatus;

    @ManyToOne
    private Title gender;

    @ManyToOne
    private Country citizenship;


}
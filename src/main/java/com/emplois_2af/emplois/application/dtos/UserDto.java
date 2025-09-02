package com.emplois_2af.emplois.application.dtos;

import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.dtos.ref.LocationDto;
import com.emplois_2af.emplois.application.dtos.ref.MaritalStatusDto;
import com.emplois_2af.emplois.application.dtos.ref.TitleDto;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstname;

    @NotBlank(message = "Last name is required")
    private String lastname;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String email;

    private String address;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=\\S+$).{8,}$",
            message = "Password must be at least 8 characters long and contain at least one digit, one uppercase letter, one lowercase letter"
    )
    private String password;

    private Instant codeExpiration;

    private Long avatarId;
    private Long coverId;
    private String facebook;
    private String linkedin;
    private String twitter;
    private String pinterest;

    @Past(message = "Date of birth must be in the past")
    private Instant dateOfBirth;

    @Pattern(regexp = "^\\+?[1-9][0-9]{7,14}$", message = "Please provide a valid phone number")
    private String phone;

    private String facebook;
    private String linkedin;
    private String twitter;
    private String pinterest;

    @NotBlank(message = "Username is required")
    @Pattern(regexp = "^[a-zA-Z0-9._-]{3,}$", message = "Username must be at least 3 characters long and can only contain letters, numbers, dots, underscores, and hyphens")
    private String username;

    private MaritalStatusDto maritalStatus;
    private TitleDto gender;
    private CountryDto citizenship;

    private String location;
    private String locale;

    private boolean enabled;

    private String verificationCode;
    private String resetPasswordCode;

    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;

    private Instant emailVerifiedAt;
    private Instant createdAt;
    private Long smsVerificationCode;
    private Instant lastLogin;
    private boolean emailVerified;
}

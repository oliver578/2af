package com.emplois_2af.emplois.infra.services;


import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.mappers.UserMapper;
import com.emplois_2af.emplois.application.services.IUserService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.User;
import com.emplois_2af.emplois.domain.ref.*;
import com.emplois_2af.emplois.infra.repositories.IUserRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ICountryRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ILocationRepository;
import com.emplois_2af.emplois.infra.repositories.ref.IMaritalStatusRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ITitleRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Data
@Service
public class UserService implements IUserService {

    @Autowired
    private IUserRepository userRepository;
    @Autowired
    private ILocationRepository locationRepository;

    @Autowired
    private IMaritalStatusRepository maritalStatusRepository;

    @Autowired
    private ITitleRepository titleRepository;

    @Autowired
    private ICountryRepository countryRepository;
    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDto create(UserDto userDto) {
        Country citizenship = userDto.getCitizenship() != null ? countryRepository.findById(userDto.getCitizenship().getId()).orElse(null) : null;
        Title gender = userDto.getGender() != null ? titleRepository.findById(userDto.getGender().getId()).orElse(null) : null;
        MaritalStatus maritalStatus = userDto.getMaritalStatus() != null ? maritalStatusRepository.findById(userDto.getMaritalStatus().getId()).orElse(null) : null;
        User user = User.builder()
                .firstname(userDto.getFirstname())
                .lastname(userDto.getLastname())
                .username(userDto.getUsername())
                .location(userDto.getLocation())
                .gender(gender)
                .citizenship(citizenship)
                .maritalStatus(maritalStatus)
                .email(userDto.getEmail())
                .address(userDto.getAddress())
                .password(userDto.getPassword())
                .dateOfBirth(userDto.getDateOfBirth())
                .phone(userDto.getPhone())
                .emailVerifiedAt(Instant.now())
                .verificationCode(generateVerificationCode())
                .enabled(userDto.isEnabled())
                .createdAt(Instant.now())
                .createdBy("")
                .lastLogin(Instant.now())
                .emailVerified(false)
                .enabled(false)
                .build();
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public List<UserDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public UserDto findById(Long id) {
        return userMapper.toDto(userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id)));
    }

    @Override
    public List<UserDto> findAll() {
        return userRepository.findAll().stream().map(userMapper::toDto).toList();
    }

    @Override
    public Page<UserDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return userRepository.findAll(pageable).map(userMapper::toDto);
    }

    @Override
    public UserDto update(UserDto userDto) {
        Country citizenship = userDto.getCitizenship() != null ? countryRepository.findById(userDto.getCitizenship().getId()).orElse(null) : null;
        Title gender = userDto.getGender() != null ? titleRepository.findById(userDto.getGender().getId()).orElse(null) : null;
        MaritalStatus maritalStatus = userDto.getMaritalStatus() != null ? maritalStatusRepository.findById(userDto.getMaritalStatus().getId()).orElse(null) : null;
        User user = userRepository.findById(userDto.getId()).orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userDto.getId()));

        user.setFirstname(userDto.getFirstname());
        user.setLastname(userDto.getLastname());
        user.setLocation(userDto.getLocation());
        user.setEmail(userDto.getEmail());
        user.setAddress(userDto.getAddress());
        user.setGender(gender);
        user.setMaritalStatus(maritalStatus);
        user.setCitizenship(citizenship);
        user.setPassword(userDto.getPassword());
        user.setDateOfBirth(userDto.getDateOfBirth());
        user.setPhone(userDto.getPhone());
        user.setUpdatedBy("");
        user.setUpdatedAt(Instant.now());
        user.setUsername(userDto.getUsername());
        user.setResetPasswordCode(userDto.getResetPasswordCode());
        user.setSmsVerificationCode(userDto.getSmsVerificationCode());
        user.setEmailVerified(userDto.isEmailVerified());
        user.setEmailVerifiedAt(userDto.getEmailVerifiedAt());
        user.setVerificationCode(userDto.getVerificationCode());
        user.setEnabled(userDto.isEnabled());


        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public boolean delete(Long id) {
        userRepository.deleteById(id);
        return true;
    }


    @Override
    public UserDto verifyEmail(String verificationCode) {
        return null;
    }

    @Override
    public UserDto verifySmsCode(Long userId, Long smsCode) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (!smsCode.equals(user.getSmsVerificationCode())) {
            throw new IllegalArgumentException("Invalid SMS verification code");
        }

        user.setSmsVerificationCode(null);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public Optional<UserDto> findByEmail(String email) {
        System.out.println(email);
        return userRepository.findByEmail(email).map(userMapper::toDto);
    }

    @Override
    public Optional<UserDto> findByVerificationCode(String token) {
        return userRepository.findByVerificationCode(token).map(userMapper::toDto);
    }

    private String generateVerificationCode() {
        return String.format("%06d", new Random().nextInt(999999));
    }

    private Long generateSmsVerificationCode() {

        return 100000L + (long) (Math.random() * 900000L);
    }

}

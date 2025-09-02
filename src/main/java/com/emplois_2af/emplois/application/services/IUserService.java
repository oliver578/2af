package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.UserDto;

import java.util.Optional;


public interface IUserService extends IService<UserDto> {

    UserDto verifyEmail(String verificationCode);

    UserDto verifySmsCode(Long userId, Long smsCode);

    Optional<UserDto> findByEmail(String email);

    Optional<UserDto> findByVerificationCode(String token);
}

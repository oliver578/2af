package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.dtos.ref.LocationDto;
import com.emplois_2af.emplois.application.dtos.ref.MaritalStatusDto;
import com.emplois_2af.emplois.application.dtos.ref.TitleDto;
import com.emplois_2af.emplois.application.services.IUserService;
import com.emplois_2af.emplois.application.services.ref.ICountryService;
import com.emplois_2af.emplois.application.services.ref.ILocationService;
import com.emplois_2af.emplois.application.services.ref.ITitleService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/users")
@Data
public class UserController {

    @Autowired
    private IUserService userService;
    @Autowired
    private ILocationService locationService;

    @Autowired
    private ICountryService countryService;
    @Autowired
    private ITitleService titleService;

    @GetMapping("/hello")
    private String sayHello() {
        return "Hello world";
    }


    @PostMapping
    public UserDto create(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("email") String email,
            @RequestParam("address") String address,
            @RequestParam("password") String password,
            @RequestParam("gender") Long genderId,
            @RequestParam("citizenship") Long citizenshipId,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("phone") String phone,
            @RequestParam("username") String username,
            @RequestParam(value = "verificationCode", required = false) String verificationCode,
            @RequestParam(value = "smsVerificationCode", required = false) Long smsVerificationCode,
            @RequestParam(value = "emailVerified", defaultValue = "false") boolean emailVerified,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "maritalStatusId", required = false) Long maritalStatusId
    ) {
        CountryDto citizenship = CountryDto.builder().id(citizenshipId).build();
        TitleDto gender = TitleDto.builder().id(genderId).build();
        MaritalStatusDto maritalStatus = MaritalStatusDto.builder().id(maritalStatusId).build();
        UserDto userDto = UserDto.builder()
                .firstname(firstname)
                .lastname(lastname)
                .email(email)
                .gender(gender)
                .citizenship(citizenship)
                .maritalStatus(maritalStatus)
                .password(password)
                .location(location)
                .dateOfBirth(dateOfBirth)
                .address(address)
                .phone(phone)
                .username(username)
                .verificationCode(verificationCode)
                .smsVerificationCode(smsVerificationCode)
                .emailVerified(emailVerified)
                .build();
        return userService.create(userDto);
    }

    @GetMapping("/{id}/show")
    public UserDto findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping
    public List<UserDto> findAll() {
        return userService.findAll();
    }

    @GetMapping("/search")
    public Page<UserDto> search(CustomPageRequest pageRequest) {
        return userService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public UserDto update(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("address") String address,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("phone") String phone,
            @RequestParam("username") String username,
            @RequestParam(value = "verificationCode", required = false) String verificationCode,
            @RequestParam(value = "smsVerificationCode", required = false) Long smsVerificationCode,
            @RequestParam(value = "emailVerified", required = false) Boolean emailVerified,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "citizenshipId", required = false) Long citizenshipId,
            @RequestParam(value = "genderId", required = false) Long genderId,
            @RequestParam(value = "maritalStatusId", required = false) Long maritalStatusId
    ) {
        CountryDto citizenship = CountryDto.builder().id(citizenshipId).build();
        TitleDto gender = TitleDto.builder().id(genderId).build();
        MaritalStatusDto maritalStatus = MaritalStatusDto.builder().id(maritalStatusId).build();
        UserDto userDto = UserDto.builder()
                .firstname(firstname)
                .lastname(lastname)
                .email(email)
                .gender(gender)
                .citizenship(citizenship)
                .maritalStatus(maritalStatus)
                .password(password)
                .location(location)
                .dateOfBirth(dateOfBirth)
                .address(address)
                .phone(phone)
                .username(username)
                .verificationCode(verificationCode)
                .smsVerificationCode(smsVerificationCode)
                .emailVerified(emailVerified)
                .build();
        return userService.update(userDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return userService.delete(id);
    }

    @PostMapping("/verify-email/{code}")
    public UserDto verifyEmail(@PathVariable String code) {
        return userService.verifyEmail(code);
    }

    @PostMapping("/{userId}/verify-sms/{code}")
    public UserDto verifySmsCode(
            @PathVariable Long userId,
            @PathVariable Long code
    ) {
        return userService.verifySmsCode(userId, code);
    }

    @PostMapping("/{id}/last-login")
    public UserDto updateLastLogin(@PathVariable Long id) {
        UserDto userDto = userService.findById(id);
        return userService.update(userDto);
    }


}
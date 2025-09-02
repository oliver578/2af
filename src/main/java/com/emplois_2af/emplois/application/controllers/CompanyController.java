package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.dtos.ref.LocationDto;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.ICompanyService;
import com.emplois_2af.emplois.application.services.IDocumentService;
import com.emplois_2af.emplois.application.services.IFileService;
import com.emplois_2af.emplois.application.services.ref.ILocationService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/companies")
@Data
public class CompanyController {

    @Autowired
    private ICompanyService companyService;

    @Autowired
    private IAuthService authService;
    @Autowired
    private ILocationService locationService;
    @Autowired
    private IFileService fileService;
    @Autowired
    private IDocumentService documentService;

    @GetMapping("/hello")
    private String sayHello() {
        return "Hello world";
    }

    @PostMapping
    public CompanyDto create(

            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("phone") String phone,
            @RequestParam("location") String location,
            @RequestParam("companyName") String companyName,
            @RequestParam("companyAddress") String companyAddress,
            @RequestParam("taxIdentificationNumber") String taxIdentificationNumber,
            @RequestParam("website") String website,
            @RequestParam("verificationCode") String verificationCode,
            @RequestParam("smsVerificationCode") Long smsVerificationCode
    ) {
        CompanyDto companyDto = CompanyDto.builder()
                .name(companyName)
                .firstname(firstname)
                .lastname(lastname)
                .username(username)
                .email(email)
                .verificationCode(verificationCode)
                .smsVerificationCode(smsVerificationCode)
                .phone(phone)
                .location(location)
                .companyAddress(companyAddress)
                .taxIdentificationNumber(taxIdentificationNumber)
                .password(password)
                .dateOfBirth(dateOfBirth)
                .website(website)
                .build();
        return companyService.create(companyDto);
    }

    @GetMapping("/{id}/show")
    public CompanyDto findById(@PathVariable Long id) {
        return companyService.findById(id);
    }

    @GetMapping
    public List<CompanyDto> findAll() {
        return companyService.findAll();
    }

    @GetMapping("/search")
    public Page<CompanyDto> search(CustomPageRequest pageRequest) {
        return companyService.search(pageRequest);
    }

    @PutMapping()
    public CompanyDto update(
            @PathVariable Long id,

            @RequestParam("location") String location,
            @RequestParam("companyName") String name,
            @RequestParam("taxIdentificationNumber") String taxIdentificationNumber,
            @RequestParam("website") String website,
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("username") String username,
            @RequestParam("address") String address,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("phone") String phone
    ) {
        CompanyDto companyDto = CompanyDto.builder()
                .id(id)
                .name(name)
                .website(website)
                .location(location)
                .taxIdentificationNumber(taxIdentificationNumber)
                .firstname(firstname)
                .lastname(lastname)
                .username(username)
                .email(email)
                .address(address)
                .password(password)
                .dateOfBirth(dateOfBirth)
                .phone(phone)
                .build();
        return companyService.updateCompanyProfile(companyDto);
    }

    @PutMapping("/updateCompanyProfile")
    public CompanyDto updateCompanyProfile(
            @RequestParam("location") String location,
            @RequestParam(value = "website", required = false) String website,
            @RequestParam(value = "facebook", required = false) String facebook,
            @RequestParam(value = "pinterest", required = false) String pinterest,
            @RequestParam(value = "linkedin", required = false) String linkedin,
            @RequestParam(value = "twitter", required = false) String twitter,
            @RequestParam(value = "logo", required = false) MultipartFile logo,
            @RequestParam(value = "cover", required = false) MultipartFile cover,

            Authentication authentication
    ) throws AuthenticationException {
        CompanyDto currentCompany = authService.connectedCompany(authentication);
        CompanyDto companyDto = CompanyDto.builder()
                .id(currentCompany.getId())
                .location(location)
                .website(website)
                .facebook(facebook)
                .pinterest(pinterest)
                .linkedin(linkedin)
                .twitter(twitter)
                .build();
        if (logo != null) {
            String path = fileService.storeFile( "companies/"+companyDto.getId(), logo);
            System.out.println(path);
            if (path != null) {
                DocumentDto d = documentService.create( DocumentDto.builder()
                        .title("Avatar")
                        .path(path)
                        .ownerId(companyDto.getId())
                        .build()) ;
                companyDto.setAvatarId(d.getId());
            }
        }
        if (cover != null) {
            String path = fileService.storeFile( "companies/"+companyDto.getId(), cover);
            System.out.println(path);
            if (path != null) {
                DocumentDto d = documentService.create( DocumentDto.builder()
                        .title("Cover")
                        .path(path)
                        .ownerId(companyDto.getId())
                        .build()) ;
                companyDto.setCoverId(d.getId());
            }
        }
        return companyService.updateCompanyProfile(companyDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return companyService.delete(id);
    }

    @PutMapping("/updatePassword")
    public CompanyDto updateNetworkProfile(
            @RequestParam("password") String password,
            Authentication authentication
    ) throws AuthenticationException {
        UserDto currentUser = authService.connectedUser(authentication);
        CompanyDto companyDto = CompanyDto.builder()
                .id(currentUser.getId())
                .password(password)
                .build();
        return authService.updateCompanyPassword(companyDto);
    }
}

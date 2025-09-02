package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.dtos.MailDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.dtos.auth.AuthRequestDto;
import com.emplois_2af.emplois.application.dtos.auth.PasswordRequestDto;
import com.emplois_2af.emplois.application.dtos.auth.RefreshRequestDto;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.IMailService;
import com.emplois_2af.emplois.application.services.IUserService;
import com.emplois_2af.emplois.application.utils.Helper;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
@Data
public class AuthController {

    @Autowired
    private IAuthService authService;
    @Autowired
    private IMailService mailService;
    @Autowired
    private IUserService userService;

    @Value("${app.apiUrl}")
    private String apiUrl;
    @Value("${app.frontUrl}")
    private String frontUrl;
    @Value("${keycloak.client.id}")
    private String clientId;
    @Value("${keycloak.client.secret}")
    private String clientSecret;
    @Value("${keycloak.uri}")
    private String keycloakUri;
    @Value("${keycloak.logout-url}")
    private String keycloakLogoutUrl;
    @Autowired
    private RestTemplate restTemplate;


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequestDto authRequestDto) {
        try {
            return ResponseEntity.ok(authService.login(authRequestDto));
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return  null;
        }
    }

    @PostMapping("/loginKeycloak")
    public ResponseEntity<?> loginKeycloak(@RequestBody AuthRequestDto authRequest) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
            requestBody.add("client_id", clientId);
            requestBody.add("client_secret", clientSecret);
            requestBody.add("grant_type", "password");
            requestBody.add("username", authRequest.getUsername());
            requestBody.add("password", authRequest.getPassword());

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.exchange(keycloakUri, HttpMethod.POST, request, Map.class);
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null && response.getBody().containsKey("access_token")) {
                return ResponseEntity.ok(response.getBody());
            } else {
                System.out.println("no access token");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
            }
        } catch (HttpClientErrorException e) {
            System.out.println(e.getMessage());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
        }
    }


    @PostMapping("/register")
    public UserDto register(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("name") String name,
            @RequestParam("sector") Long sectorId,
            @RequestParam("password") String password,
            @RequestParam("userType") String userType
    ) {
        UserDto userDto = null;
        String token = UUID.randomUUID().toString();
        if (Objects.equals(userType, "Candidat")) {
            System.out.println("yessss");
            userDto = authService.registerCandidate(CandidateDto.builder()
                    .firstname(firstname)
                    .lastname(lastname)
                    .username(username)
                    .email(email)
                    .password(password)
                    .enabled(false)
                    .verificationCode(token)
                    .build());
        } else if (Objects.equals(userType, "Employeur")) {
            userDto = authService.registerCompany(CompanyDto.builder()
                    .firstname(firstname)
                    .lastname(lastname)
                    .username(username)
                    .email(email)
                    .name(name)
                    .enabled(false)
                    .password(password)
                    .verificationCode(token)
                    .build());
        } else {
            UserDto user = UserDto.builder()
                    .firstname(firstname)
                    .lastname(lastname)
                    .username(username)
                    .email(email)
                    .password(password)
                    .enabled(false)
                    .verificationCode(token)
                    .build();
            userDto = authService.register(user);
        }
        String activationLink = apiUrl+"/auth/activate?token=" + token;
        String emailContent = """
            <p>Bienvenue !</p>
            <p>Cliquez sur le lien suivant pour activer votre compte :</p>
            <p><a href="%s">Activer mon compte</a></p>
            """.formatted(activationLink);
        mailService.sentMail(MailDto.builder()
                        .subject("Activation du compte")
                        .message(emailContent)
                        .user(userDto)
                .build());
        return userDto;
    }
    @GetMapping("/activate")
    public ResponseEntity<Void> activate(@RequestParam String token) {
        UserDto existed = userService.findByVerificationCode(token).orElse(null);
        if (existed != null) {
            existed.setVerificationCode("");
            existed.setEmailVerified(true);
            existed.setEnabled(true);
            existed.setEmailVerifiedAt(Instant.now());
            userService.update(existed);
            URI redirectUri = URI.create(frontUrl+"/activation-success");
            return ResponseEntity.status(HttpStatus.FOUND).location(redirectUri).build();
        }
        URI redirectUri = URI.create(frontUrl+"/activation-failed");
        return ResponseEntity.status(HttpStatus.FOUND).location(redirectUri).build();
    }


    @PostMapping("/passwordRequest")
    public ResponseEntity<?> passwordRequest(@RequestBody PasswordRequestDto request) {
            String code = Helper.generateDigitNumber(6) + "";
            UserDto existed = userService.findByEmail(request.getEmail()).orElse(null);
            if(existed != null) {
                existed.setResetPasswordCode(code);
                userService.update(existed);
                String emailContent = """
                        <p>Bonjour !</p>
                        <p>Votre code de réinitialisation : %s</p>
                        """.formatted(code);
                mailService.sentMail(MailDto.builder()
                                .subject("Code de réinitialisation du mot de passe")
                        .message(emailContent)
                        .user(existed)
                        .build());
                return ResponseEntity.ok("success");
            }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
    }

    @PostMapping("/verifyCode")
    public ResponseEntity<?> verifyCode(@RequestBody PasswordRequestDto request) {
            UserDto existed = userService.findByEmail(request.getEmail()).orElse(null);
            if(existed != null && Objects.equals(existed.getResetPasswordCode(), request.getCode())) {
                return ResponseEntity.ok("success");
            }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
    }

    @PostMapping("/resetPassword")
    public ResponseEntity<?> resetPassword(@RequestBody PasswordRequestDto request) {

            UserDto existed = userService.findByEmail(request.getEmail()).orElse(null);
            if(existed != null && Objects.equals(existed.getResetPasswordCode(), request.getCode())) {
                existed.setPassword(BCrypt.hashpw(request.getPassword(), BCrypt.gensalt()));
                existed.setResetPasswordCode("");
                userService.update(existed);
                String emailContent = """
                        <p>Bonjour !</p>
                        <p>Votre mot de passe a été modifié avec succès</p>
                        """;
                mailService.sentMail(MailDto.builder()
                        .subject("Modification mot de passe")
                        .build());
                return ResponseEntity.ok("success");
            }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("AUTH_INVALID_CREDENTIALS");
    }



    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequestDto refreshRequestDto) {
        return authService.refresh(refreshRequestDto);
    }

    @GetMapping
    public ResponseEntity<UserDto> connectedUser(Authentication authentication) {
        try {
            UserDto user = authService.connectedUser(authentication);
            if(user.isEnabled()) return ResponseEntity.ok(user);
            else return ResponseEntity.status(401).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(null);
        }
    }

    @GetMapping("candidate")
    public ResponseEntity<UserDto> connectedCandidate(Authentication authentication) {
        try {
            CandidateDto user = authService.connectedCandidate(authentication);
            if(user.isEnabled()) return ResponseEntity.ok(user);
            else return ResponseEntity.status(401).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(null);
        }
    }

    @GetMapping("company")
    public ResponseEntity<UserDto> connectedCompany(Authentication authentication) {
        try {
            CompanyDto user = authService.connectedCompany(authentication);
            if(user.isEnabled()) return ResponseEntity.ok(user);
            else return ResponseEntity.status(401).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(null);
        }
    }


}

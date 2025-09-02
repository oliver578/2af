package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.MailDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.mappers.UserMapper;
import com.emplois_2af.emplois.application.services.IMailService;
import com.emplois_2af.emplois.domain.User;
import com.emplois_2af.emplois.infra.repositories.IUserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Random;

@Data
@Service

public class VerificationCodeService {
    @Autowired
    private IMailService mailService;
    @Autowired
    private IUserRepository userRepository;
    @Autowired
    private UserMapper userMapper;
    
    public void sendVerificationCode(User user) {
        // Generate a code
        String code = generateRandomCode();
        
        // Stock the code and his expirationDate
        user.setVerificationCode(code);
        user.setCodeExpiration(Instant.now().plus(Duration.ofMinutes(5)));
       user = userRepository.save(user);

        UserDto userDto = userMapper.toDto(user);
        MailDto mail = MailDto.builder() // Utilise le builder pattern
                .user(userDto)
                .subject("Code de vérification")
                .message("<h1>Votre code de vérification</h1><p>Utilisez le code suivant pour valider votre action : <strong>" + code + "</strong></p>")
                .build();
        mailService.sentMail(mail);
    }
    
    public boolean verifyCode(User user, String code) {
        if (user.getVerificationCode() != null && 
            user.getVerificationCode().equals(code) && 
            Instant.now().isBefore(user.getCodeExpiration())) {
            
            // Code validate, reinitialise
            user.setVerificationCode(null);
            user.setCodeExpiration(null);
            userRepository.save(user);
            
            return true;
        }
        return false;
    }
    
    private String generateRandomCode() {
        return String.format("%06d", new Random().nextInt(999999));
    }
}
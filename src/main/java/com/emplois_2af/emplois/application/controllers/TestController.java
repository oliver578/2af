package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.MailDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.IMailService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tests")
@Data
public class TestController {

    @Autowired
    private IAuthService authService;
    @Autowired
    private IMailService mailService;


    @GetMapping("/hello")
    public String test() {
        MailDto mail = MailDto.builder()
                .user(UserDto.builder().email("onesime.allaphie@gmail.com").firstname("Onesime").build())
                .message("You are welcome in this place")
                .subject("welcoming")
                .build();
        mailService.sentMail(mail);
        return "Every thing is well";
    }


}

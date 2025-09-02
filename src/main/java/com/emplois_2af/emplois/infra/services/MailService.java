package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.MailDto;
import com.emplois_2af.emplois.application.services.IMailService;
import com.emplois_2af.emplois.application.services.INotificationService;
import com.emplois_2af.emplois.domain.User;
import jakarta.mail.internet.MimeMessage;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Objects;

@Data
@Service
public class MailService implements IMailService {
    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.from}")
    private String systemEmail;

    @Async
    @Override
    public void sentMail(MailDto mail) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = null;
        try {
            helper = new MimeMessageHelper(mimeMessage, true);
            helper.setFrom(systemEmail);
            helper.setTo(mail.getUser().getEmail());
            helper.setSubject(mail.getSubject());
            helper.setText(mail.getMessage(), true);

            if (mail.getDocument() != null) {
                FileSystemResource file = new FileSystemResource(new File(mail.getDocument().getPath()));
                helper.addAttachment(Objects.requireNonNull(file.getFilename()), file);
            }

            mailSender.send(mimeMessage);
            System.out.println("sending  mail with attachment to " + mail.getUser().getEmail());
        } catch (Exception e) {
            System.out.println("Error while sending mail: " + e.getMessage());
        }

    }


}

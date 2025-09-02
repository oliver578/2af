package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.MailDto;
import com.emplois_2af.emplois.domain.User;

public interface IMailService {
    void sentMail(MailDto mail);
}

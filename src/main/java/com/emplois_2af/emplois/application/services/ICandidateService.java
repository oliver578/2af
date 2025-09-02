package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.CandidateDto;

public interface ICandidateService extends IService<CandidateDto> {
    CandidateDto updateProfile(CandidateDto candidateDto);

<<<<<<< HEAD
    CandidateDto updateProfessionalProfile(CandidateDto candidateDto);

    CandidateDto updateNetworkProfile(CandidateDto candidateDto);

    CandidateDto findByEmail(String email);
=======
    CandidateDto updateProfessional(CandidateDto candidateDto);

    CandidateDto updateNetwork(CandidateDto candidateDto);
>>>>>>> 71151d8292eca0a43c8c9d777f05f92d343bb307
}

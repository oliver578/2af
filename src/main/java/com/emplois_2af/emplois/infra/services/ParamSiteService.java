package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.ParamSiteDto;
import com.emplois_2af.emplois.application.mappers.ParamSiteMapper;
import com.emplois_2af.emplois.application.services.IParamSiteService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ParamSite;
import com.emplois_2af.emplois.infra.repositories.IParamSiteRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@Data
public class ParamSiteService implements IParamSiteService {

    @Autowired
    private IParamSiteRepository paramSiteRepository;

    @Autowired
    private ParamSiteMapper paramSiteMapper;

    @Override
    public ParamSiteDto create(ParamSiteDto paramSiteDto) {
        ParamSite paramSite = ParamSite.builder()
                .logo(paramSiteDto.getLogo())
                .textAbout(paramSiteDto.getTextAbout())
                .textWelcome(paramSiteDto.getTextWelcome())
                .contactText(paramSiteDto.getContactText())
                .copyrightText(paramSiteDto.getCopyrightText())
                .facebookUrl(paramSiteDto.getFacebookUrl())
                .instagramUrl(paramSiteDto.getInstagramUrl())
                .twitterUrl(paramSiteDto.getTwitterUrl())
                .youtubeUrl(paramSiteDto.getYoutubeUrl())
                .linkedinUrl(paramSiteDto.getLinkedinUrl())
                .siteName(paramSiteDto.getSiteName())
                .siteDescription(paramSiteDto.getSiteDescription())
                .favicon(paramSiteDto.getFavicon())
                .themeColor(paramSiteDto.getThemeColor())
                .emailContact(paramSiteDto.getEmailContact())
                .phoneContact(paramSiteDto.getPhoneContact())
                .address(paramSiteDto.getAddress())
                .metaTitle(paramSiteDto.getMetaTitle())
                .metaDescription(paramSiteDto.getMetaDescription())
                .googleAnalyticsId(paramSiteDto.getGoogleAnalyticsId())
                .homepageBannerImage(paramSiteDto.getHomepageBannerImage())
                .homepageVideoUrl(paramSiteDto.getHomepageVideoUrl())
                .maintenanceMode(paramSiteDto.getMaintenanceMode())
                .currency(paramSiteDto.getCurrency())
                .timezone(paramSiteDto.getTimezone())
                .defaultLanguage(paramSiteDto.getDefaultLanguage())
                .termsConditionsUrl(paramSiteDto.getTermsConditionsUrl())
                .privacyPolicyUrl(paramSiteDto.getPrivacyPolicyUrl())
                .supportEmail(paramSiteDto.getSupportEmail())
                .supportPhone(paramSiteDto.getSupportPhone())
                .whatsappUrl(paramSiteDto.getWhatsappUrl())
                .telegramUrl(paramSiteDto.getTelegramUrl())
                .seoKeywords(paramSiteDto.getSeoKeywords())
                .defaultUserRole(paramSiteDto.getDefaultUserRole())
                .createdAt(Instant.now())
                .build();

        return paramSiteMapper.toDto(paramSiteRepository.save(paramSite));
    }

    @Override
    public List<ParamSiteDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public ParamSiteDto findById(Long id) {
        return paramSiteMapper.toDto(paramSiteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ParamSite not found with id: " + id)));
    }

    @Override
    public List<ParamSiteDto> findAll() {
        return paramSiteRepository.findAll().stream().map(paramSiteMapper::toDto).toList();
    }

    @Override
    public Page<ParamSiteDto> search(CustomPageRequest pageRequest) {
        return null;
    }


    @Override
    public ParamSiteDto update(ParamSiteDto paramSiteDto) {
        ParamSite paramSite = paramSiteRepository.findById(paramSiteDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("ParamSite not found with id: " + paramSiteDto.getId()));

        paramSite.setLogo(paramSiteDto.getLogo());
        paramSite.setTextAbout(paramSiteDto.getTextAbout());
        paramSite.setTextWelcome(paramSiteDto.getTextWelcome());
        paramSite.setContactText(paramSiteDto.getContactText());
        paramSite.setCopyrightText(paramSiteDto.getCopyrightText());
        paramSite.setFacebookUrl(paramSiteDto.getFacebookUrl());
        paramSite.setInstagramUrl(paramSiteDto.getInstagramUrl());
        paramSite.setTwitterUrl(paramSiteDto.getTwitterUrl());
        paramSite.setYoutubeUrl(paramSiteDto.getYoutubeUrl());
        paramSite.setLinkedinUrl(paramSiteDto.getLinkedinUrl());
        paramSite.setSiteName(paramSiteDto.getSiteName());
        paramSite.setSiteDescription(paramSiteDto.getSiteDescription());
        paramSite.setFavicon(paramSiteDto.getFavicon());
        paramSite.setThemeColor(paramSiteDto.getThemeColor());
        paramSite.setEmailContact(paramSiteDto.getEmailContact());
        paramSite.setPhoneContact(paramSiteDto.getPhoneContact());
        paramSite.setAddress(paramSiteDto.getAddress());
        paramSite.setMetaTitle(paramSiteDto.getMetaTitle());
        paramSite.setMetaDescription(paramSiteDto.getMetaDescription());
        paramSite.setGoogleAnalyticsId(paramSiteDto.getGoogleAnalyticsId());
        paramSite.setHomepageBannerImage(paramSiteDto.getHomepageBannerImage());
        paramSite.setHomepageVideoUrl(paramSiteDto.getHomepageVideoUrl());
        paramSite.setMaintenanceMode(paramSiteDto.getMaintenanceMode());
        paramSite.setCurrency(paramSiteDto.getCurrency());
        paramSite.setTimezone(paramSiteDto.getTimezone());
        paramSite.setDefaultLanguage(paramSiteDto.getDefaultLanguage());
        paramSite.setTermsConditionsUrl(paramSiteDto.getTermsConditionsUrl());
        paramSite.setPrivacyPolicyUrl(paramSiteDto.getPrivacyPolicyUrl());
        paramSite.setSupportEmail(paramSiteDto.getSupportEmail());
        paramSite.setSupportPhone(paramSiteDto.getSupportPhone());
        paramSite.setWhatsappUrl(paramSiteDto.getWhatsappUrl());
        paramSite.setTelegramUrl(paramSiteDto.getTelegramUrl());
        paramSite.setSeoKeywords(paramSiteDto.getSeoKeywords());
        paramSite.setDefaultUserRole(paramSiteDto.getDefaultUserRole());
        paramSite.setUpdatedAt(Instant.now());

        return paramSiteMapper.toDto(paramSiteRepository.save(paramSite));
    }

    @Override
    public boolean delete(Long id) {
        paramSiteRepository.deleteById(id);
        return true;
    }
}

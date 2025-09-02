package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.ParamSiteDto;
import com.emplois_2af.emplois.application.services.IParamSiteService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/param-site")
public class ParamSiteController {

    @Autowired
    private IParamSiteService paramSiteService;

    @PostMapping
    public ParamSiteDto create(
            @RequestParam("logo") String logo,
            @RequestParam("textAbout") String textAbout,
            @RequestParam("textWelcome") String textWelcome,
            @RequestParam("contactText") String contactText,
            @RequestParam("copyrightText") String copyrightText,
            @RequestParam("facebookUrl") String facebookUrl,
            @RequestParam("instagramUrl") String instagramUrl,
            @RequestParam("twitterUrl") String twitterUrl,
            @RequestParam("youtubeUrl") String youtubeUrl,
            @RequestParam("linkedinUrl") String linkedinUrl,
            @RequestParam("siteName") String siteName,
            @RequestParam("siteDescription") String siteDescription,
            @RequestParam("favicon") String favicon,
            @RequestParam("themeColor") String themeColor,
            @RequestParam("emailContact") String emailContact,
            @RequestParam("phoneContact") String phoneContact,
            @RequestParam("address") String address,
            @RequestParam("metaTitle") String metaTitle,
            @RequestParam("metaDescription") String metaDescription,
            @RequestParam("googleAnalyticsId") String googleAnalyticsId,
            @RequestParam("homepageBannerImage") String homepageBannerImage,
            @RequestParam("homepageVideoUrl") String homepageVideoUrl,
            @RequestParam("maintenanceMode") Boolean maintenanceMode,
            @RequestParam("currency") String currency,
            @RequestParam("timezone") String timezone,
            @RequestParam("defaultLanguage") String defaultLanguage,
            @RequestParam("termsConditionsUrl") String termsConditionsUrl,
            @RequestParam("privacyPolicyUrl") String privacyPolicyUrl,
            @RequestParam("supportEmail") String supportEmail,
            @RequestParam("supportPhone") String supportPhone,
            @RequestParam("whatsappUrl") String whatsappUrl,
            @RequestParam("telegramUrl") String telegramUrl,
            @RequestParam("seoKeywords") String seoKeywords,
            @RequestParam("defaultUserRole") String defaultUserRole
    ) {
        ParamSiteDto paramSiteDto = ParamSiteDto.builder()
                .logo(logo)
                .textAbout(textAbout)
                .textWelcome(textWelcome)
                .contactText(contactText)
                .copyrightText(copyrightText)
                .facebookUrl(facebookUrl)
                .instagramUrl(instagramUrl)
                .twitterUrl(twitterUrl)
                .youtubeUrl(youtubeUrl)
                .linkedinUrl(linkedinUrl)
                .siteName(siteName)
                .siteDescription(siteDescription)
                .favicon(favicon)
                .themeColor(themeColor)
                .emailContact(emailContact)
                .phoneContact(phoneContact)
                .address(address)
                .metaTitle(metaTitle)
                .metaDescription(metaDescription)
                .googleAnalyticsId(googleAnalyticsId)
                .homepageBannerImage(homepageBannerImage)
                .homepageVideoUrl(homepageVideoUrl)
                .maintenanceMode(maintenanceMode)
                .currency(currency)
                .timezone(timezone)
                .defaultLanguage(defaultLanguage)
                .termsConditionsUrl(termsConditionsUrl)
                .privacyPolicyUrl(privacyPolicyUrl)
                .supportEmail(supportEmail)
                .supportPhone(supportPhone)
                .whatsappUrl(whatsappUrl)
                .telegramUrl(telegramUrl)
                .seoKeywords(seoKeywords)
                .defaultUserRole(defaultUserRole)
                .build();
        return paramSiteService.create(paramSiteDto);
    }

    @GetMapping("/{id}/show")
    public ParamSiteDto findById(@PathVariable Long id) {
        return paramSiteService.findById(id);
    }

    @GetMapping
    public List<ParamSiteDto> findAll() {
        return paramSiteService.findAll();
    }

    @PutMapping("/{id}")
    public ParamSiteDto update(
            @PathVariable Long id,
            @RequestParam("logo") String logo,
            @RequestParam("textAbout") String textAbout,
            @RequestParam("textWelcome") String textWelcome,
            @RequestParam("contactText") String contactText,
            @RequestParam("copyrightText") String copyrightText,
            @RequestParam("facebookUrl") String facebookUrl,
            @RequestParam("instagramUrl") String instagramUrl,
            @RequestParam("twitterUrl") String twitterUrl,
            @RequestParam("youtubeUrl") String youtubeUrl,
            @RequestParam("linkedinUrl") String linkedinUrl,
            @RequestParam("siteName") String siteName,
            @RequestParam("siteDescription") String siteDescription,
            @RequestParam("favicon") String favicon,
            @RequestParam("themeColor") String themeColor,
            @RequestParam("emailContact") String emailContact,
            @RequestParam("phoneContact") String phoneContact,
            @RequestParam("address") String address,
            @RequestParam("metaTitle") String metaTitle,
            @RequestParam("metaDescription") String metaDescription,
            @RequestParam("googleAnalyticsId") String googleAnalyticsId,
            @RequestParam("homepageBannerImage") String homepageBannerImage,
            @RequestParam("homepageVideoUrl") String homepageVideoUrl,
            @RequestParam("maintenanceMode") Boolean maintenanceMode,
            @RequestParam("currency") String currency,
            @RequestParam("timezone") String timezone,
            @RequestParam("defaultLanguage") String defaultLanguage,
            @RequestParam("termsConditionsUrl") String termsConditionsUrl,
            @RequestParam("privacyPolicyUrl") String privacyPolicyUrl,
            @RequestParam("supportEmail") String supportEmail,
            @RequestParam("supportPhone") String supportPhone,
            @RequestParam("whatsappUrl") String whatsappUrl,
            @RequestParam("telegramUrl") String telegramUrl,
            @RequestParam("seoKeywords") String seoKeywords,
            @RequestParam("defaultUserRole") String defaultUserRole
    ) {
        ParamSiteDto paramSiteDto = ParamSiteDto.builder()
                .id(id)
                .logo(logo)
                .textAbout(textAbout)
                .textWelcome(textWelcome)
                .contactText(contactText)
                .copyrightText(copyrightText)
                .facebookUrl(facebookUrl)
                .instagramUrl(instagramUrl)
                .twitterUrl(twitterUrl)
                .youtubeUrl(youtubeUrl)
                .linkedinUrl(linkedinUrl)
                .siteName(siteName)
                .siteDescription(siteDescription)
                .favicon(favicon)
                .themeColor(themeColor)
                .emailContact(emailContact)
                .phoneContact(phoneContact)
                .address(address)
                .metaTitle(metaTitle)
                .metaDescription(metaDescription)
                .googleAnalyticsId(googleAnalyticsId)
                .homepageBannerImage(homepageBannerImage)
                .homepageVideoUrl(homepageVideoUrl)
                .maintenanceMode(maintenanceMode)
                .currency(currency)
                .timezone(timezone)
                .defaultLanguage(defaultLanguage)
                .termsConditionsUrl(termsConditionsUrl)
                .privacyPolicyUrl(privacyPolicyUrl)
                .supportEmail(supportEmail)
                .supportPhone(supportPhone)
                .whatsappUrl(whatsappUrl)
                .telegramUrl(telegramUrl)
                .seoKeywords(seoKeywords)
                .defaultUserRole(defaultUserRole)
                .build();
        return paramSiteService.update(paramSiteDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return paramSiteService.delete(id);
    }
}

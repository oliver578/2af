package com.emplois_2af.emplois.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParamSite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String logo;
    private String textAbout;
    private String textWelcome;
    private String contactText;
    private String copyrightText;

    private String facebookUrl;
    private String instagramUrl;
    private String twitterUrl;
    private String youtubeUrl;
    private String linkedinUrl;

    private String siteName;
    private String siteDescription;

    private String favicon;
    private String themeColor;
    private String emailContact;
    private String phoneContact;
    private String address;

    private String metaTitle;
    private String metaDescription;

    private String googleAnalyticsId;
    private String homepageBannerImage;
    private String homepageVideoUrl;

    private Boolean maintenanceMode;

    private String currency;
    private String timezone;
    private String defaultLanguage;

    private String termsConditionsUrl;
    private String privacyPolicyUrl;

    private String supportEmail;
    private String supportPhone;

    private String whatsappUrl;
    private String telegramUrl;

    private String seoKeywords;

    private String defaultUserRole;

    private Instant createdAt;

    private Instant updatedAt;
}

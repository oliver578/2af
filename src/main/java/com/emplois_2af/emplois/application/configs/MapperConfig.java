package com.emplois_2af.emplois.application.configs;

import com.emplois_2af.emplois.application.mappers.*;
import com.emplois_2af.emplois.application.mappers.ref.*;
import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
    @Bean
    public UserMapper userMapper() {
        return Mappers.getMapper(UserMapper.class);
    }


    @Bean
    public LevelMapper levelMapper() {
        return Mappers.getMapper(LevelMapper.class);
    }

    @Bean
    public LocationMapper locationMapper() {
        return Mappers.getMapper(LocationMapper.class);
    }

    @Bean
    public ProfessionMapper professionMapper() {
        return Mappers.getMapper(ProfessionMapper.class);
    }

    @Bean
    public SectorMapper sectorMapper() {
        return Mappers.getMapper(SectorMapper.class);
    }

    @Bean
    public CandidateMapper candidateMapper() {
        return Mappers.getMapper(CandidateMapper.class);
    }

    @Bean
    public DiplomaMapper diplomaMapper() {
        return Mappers.getMapper(DiplomaMapper.class);
    }

    @Bean
    public ExperienceMapper experienceMapper() {
        return Mappers.getMapper(ExperienceMapper.class);
    }

    @Bean
    public SkillsMapper skillsMapper() {
        return Mappers.getMapper(SkillsMapper.class);
    }

    @Bean
    public ContractTypeMapper contractTypeMapper() {
        return Mappers.getMapper(ContractTypeMapper.class);
    }

    @Bean
    public CompanyMapper companyMapper() {
        return Mappers.getMapper(CompanyMapper.class);
    }

    @Bean
    public ApplicationMapper applicationMapper() {
        return Mappers.getMapper(ApplicationMapper.class);
    }

    @Bean
    public InterviewMapper interviewMapper() {
        return Mappers.getMapper(InterviewMapper.class);
    }

    @Bean
    public DocumentMapper documentMapper() {
        return Mappers.getMapper(DocumentMapper.class);
    }

    @Bean
    public JobMapper jobMapper() {
        return Mappers.getMapper(JobMapper.class);
    }

    @Bean
    public NotificationMapper notificationMapper() {
        return Mappers.getMapper(NotificationMapper.class);
    }

    @Bean
    public PostMapper postMapper() {
        return Mappers.getMapper(PostMapper.class);
    }

    @Bean
    public MessageMapper messageMapper() {
        return Mappers.getMapper(MessageMapper.class);
    }

    @Bean
    public CountryMapper countryMapper() {
        return Mappers.getMapper(CountryMapper.class);
    }


    @Bean
    public TitleMapper titleMapper() {
        return Mappers.getMapper(TitleMapper.class);
    }

    @Bean
    public SalaryMapper salaryMapper() {
        return Mappers.getMapper(SalaryMapper.class);
    }

    @Bean
    public ContactMapper contactMapper() {
        return Mappers.getMapper(ContactMapper.class);
    }

    @Bean
    public MaritalStatusMapper maritalStatusMapper() {
        return Mappers.getMapper(MaritalStatusMapper.class);
    }

    @Bean
    public ParamSiteMapper paramSiteMapper() {
        return Mappers.getMapper(ParamSiteMapper.class);
    }

    @Bean
    public AvailabilityMapper availabilityMapper() {
        return Mappers.getMapper(AvailabilityMapper.class);
    }
}

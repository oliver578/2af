package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.ApplicationDto;
import com.emplois_2af.emplois.application.dtos.InterviewDto;
import com.emplois_2af.emplois.application.services.IApplicationService;
import com.emplois_2af.emplois.application.services.IInterviewService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/interviews")
@Data
public class InterviewController {

    @Autowired
    private IInterviewService interviewService;
    @Autowired
    private IApplicationService applicationService;


    @PostMapping
    public InterviewDto create(
            @RequestParam("scheduledAt") Instant scheduledAt,
            @RequestParam("name") String name,
            @RequestParam("date") Instant date,
            @RequestParam("applicationId") Long applicationId
    ) {
        ApplicationDto application = ApplicationDto.builder().id(applicationId).build();
        InterviewDto interviewDto = InterviewDto.builder()
                .name(name)
                .date(date)
                .application(application)
                .scheduledAt(scheduledAt)
                .build();
        return interviewService.create(interviewDto);
    }

    @GetMapping("/{id}/show")
    public InterviewDto findById(@PathVariable Long id) {
        return interviewService.findById(id);
    }

    @GetMapping
    public List<InterviewDto> findAll() {
        return interviewService.findAll();
    }

    @GetMapping("/search")
    public Page<InterviewDto> search(CustomPageRequest pageRequest) {
        return interviewService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public InterviewDto update(
            @PathVariable Long id,

            @RequestParam("applicationId") Long applicationId,
            @RequestParam("scheduledAt") Instant scheduledAt
    ) {
        ApplicationDto application = ApplicationDto.builder().id(applicationId).build();
        InterviewDto interviewDto = InterviewDto.builder()
                .scheduledAt(scheduledAt)
                .application(application)
                .build();
        return interviewService.update(interviewDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return interviewService.delete(id);
    }

    @GetMapping("/{applicationId}/application")
    public List<InterviewDto> findByApplicationId(@PathVariable Long applicationId) {
        return interviewService.findByApplicationId(applicationId);
    }

    @GetMapping("/search/{applicationId}/application")
    public Page<InterviewDto> findByApplicationId(@PathVariable Long applicationId, CustomPageRequest pageRequest) {
        return interviewService.findByApplicationId(applicationId, pageRequest);
    }


}

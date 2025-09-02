package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.NotificationDto;
import com.emplois_2af.emplois.application.services.INotificationService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@Data
public class NotificationController {

    @Autowired
    private INotificationService notificationService;

    @GetMapping("/hello")
    private String sayHello() {
        return "Hello world";
    }

    @PostMapping
    public NotificationDto create(
            @RequestParam("message") String message
    ) {
        NotificationDto notificationDto = NotificationDto.builder()
                .message(message)
                .build();
        return notificationService.create(notificationDto);
    }

    @GetMapping("/{id}/show")
    public NotificationDto findById(@PathVariable Long id) {
        return notificationService.findById(id);
    }

    @GetMapping
    public List<NotificationDto> findAll() {
        return notificationService.findAll();
    }

    @GetMapping("/search")
    public Page<NotificationDto> search(CustomPageRequest pageRequest) {
        return notificationService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public NotificationDto update(
            @PathVariable Long id,
            @RequestParam("message") String message
    ) {
        NotificationDto notificationDto = NotificationDto.builder()
                .message(message)
                .build();
        return notificationService.update(notificationDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return notificationService.delete(id);
    }

    @GetMapping("/{userId}/user")
    public List<NotificationDto> findByUserId(@PathVariable Long userId) {
        return notificationService.findByUserId(userId);
    }

    @GetMapping("/search/{companyId}/company")
    public Page<NotificationDto> findByUserId(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return notificationService.findByUserId(companyId, pageRequest);
    }
}

package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.NotificationDto;
import com.emplois_2af.emplois.application.mappers.NotificationMapper;
import com.emplois_2af.emplois.application.services.INotificationService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Notification;
import com.emplois_2af.emplois.infra.repositories.INotificationRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;


@Service
@Data
public class NotificationService implements INotificationService {

    @Autowired
    private INotificationRepository notificationRepository;

    @Autowired
    private NotificationMapper notificationMapper;

    @Override
    public NotificationDto create(NotificationDto notificationDto) {
        Notification notification = Notification.builder()
                .message(notificationDto.getMessage())
                .NotificationRead(false)
                .createdBy("")
                .createdAt(Instant.now())
                .build();
        return notificationMapper.toDto(notificationRepository.save(notification));
    }

    @Override
    public NotificationDto findById(Long id) {
        return notificationMapper.toDto(notificationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found with id: " + id)));
    }

    @Override
    public List<NotificationDto> findAll() {
        return notificationRepository.findAll().stream().map(notificationMapper::toDto).toList();
    }

    @Override
    public Page<NotificationDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return notificationRepository.findAll(pageable).map(notificationMapper::toDto);
    }

    @Override
    public NotificationDto update(NotificationDto notificationDto) {
        Notification notification = notificationRepository.findById(notificationDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Notification not found with id: " + notificationDto.getId()));

        notification.setMessage(notificationDto.getMessage());
        notification.setNotificationRead(notificationDto.isNotificationRead());
        notification.setUpdatedBy("");
        notification.setUpdatedAt(Instant.now());
        return notificationMapper.toDto(notificationRepository.save(notification));
    }

    @Override
    public boolean delete(Long id) {
        notificationRepository.deleteById(id);
        return true;
    }

    @Override
    public List<NotificationDto> findByUserId(Long userId) {
        return notificationRepository.findByUserId(userId).stream().map(notificationMapper::toDto).toList();
    }

    @Override
    public Page<NotificationDto> findByUserId(Long userId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return notificationRepository.findByUserId(userId, pageable).map(notificationMapper::toDto);
    }
}

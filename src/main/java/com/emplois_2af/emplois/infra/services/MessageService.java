package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.MessageDto;
import com.emplois_2af.emplois.application.mappers.MessageMapper;
import com.emplois_2af.emplois.application.services.IMessageService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Message;
import com.emplois_2af.emplois.domain.User;
import com.emplois_2af.emplois.infra.repositories.IMessageRepository;
import com.emplois_2af.emplois.infra.repositories.IUserRepository;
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
public class MessageService implements IMessageService {

    @Autowired
    private IMessageRepository messageRepository;

    @Autowired
    private MessageMapper messageMapper;
    @Autowired
    private IUserRepository userRepository;

    @Override
    public MessageDto create(MessageDto messageDto) {
        User user = messageDto.getUserId() != null ? userRepository.findById(messageDto.getUserId().getId()).orElse(null) : null;
        Message message = Message.builder()
                .user(user)
                .content(messageDto.getContent())
                .createdBy("")
                .createdAt(Instant.now())
                .sentAt(Instant.now())
                .messageRead(false)
                .build();
        return messageMapper.toDto(messageRepository.save(message));
    }

    @Override
    public List<MessageDto> findByUserId(Long userId) {
        return messageRepository.findByUserId(userId).stream().map(messageMapper::toDto).toList();
    }

    @Override
    public Page<MessageDto> findByUserId(Long userId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return messageRepository.findByUserId(userId, pageable).map(messageMapper::toDto);
    }

    @Override
    public MessageDto findById(Long id) {
        return messageMapper.toDto(messageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Message not found with id: " + id)));
    }

    @Override
    public List<MessageDto> findAll() {
        return messageRepository.findAll().stream().map(messageMapper::toDto).toList();
    }

    @Override
    public Page<MessageDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return messageRepository.findAll(pageable).map(messageMapper::toDto);
    }

    @Override
    public MessageDto update(MessageDto messageDto) {
        Message message = messageRepository.findById(messageDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Message not found with id: " + messageDto.getId()));

        message.setContent(messageDto.getContent());
        message.setMessageRead(messageDto.getMessageRead());
        message.setUpdatedBy("");
        message.setUpdatedAt(Instant.now());

        return messageMapper.toDto(messageRepository.save(message));
    }

    @Override
    public boolean delete(Long id) {
        messageRepository.deleteById(id);
        return true;
    }


}

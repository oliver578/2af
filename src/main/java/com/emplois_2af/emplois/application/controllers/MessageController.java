package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.MessageDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.services.IMessageService;
import com.emplois_2af.emplois.application.services.IUserService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
@Data
public class MessageController {

    @Autowired
    private IMessageService messageService;
    @Autowired
    private IUserService userService;


    @PostMapping
    public MessageDto create(
            @RequestParam("userId") Long userId,
            @RequestParam("content") String content,
            @RequestParam("messageRead") boolean messageRead
    ) {
        UserDto user = UserDto.builder().id(userId).build();

        MessageDto messageDto = MessageDto.builder()
                .userId(user)
                .content(content)
                .messageRead(messageRead)
                .build();
        return messageService.create(messageDto);
    }

    @GetMapping("/{id}/show")
    public MessageDto findById(@PathVariable Long id) {
        return messageService.findById(id);
    }

    @GetMapping
    public List<MessageDto> findAll() {
        return messageService.findAll();
    }

    @GetMapping("/search")
    public Page<MessageDto> search(CustomPageRequest pageRequest) {
        return messageService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public MessageDto update(
            @PathVariable Long id,
            @RequestParam("userId") Long userId,
            @RequestParam("content") String content,
            @RequestParam("messageRead") Boolean messageRead
    ) {
        UserDto user = UserDto.builder().id(userId).build();
        MessageDto messageDto = messageService.findById(id);
        messageDto.setUserId(user);
        messageDto.setContent(content);
        messageDto.setMessageRead(messageRead);
        return messageService.update(messageDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return messageService.delete(id);
    }

    @GetMapping("/{userId}/user")
    public List<MessageDto> findByUserId(@PathVariable Long userId) {
        return messageService.findByUserId(userId);
    }

    @GetMapping("/search/{companyId}/company")
    public Page<MessageDto> findByUserId(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return messageService.findByUserId(companyId, pageRequest);
    }
}

package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.ref.ContactDto;
import com.emplois_2af.emplois.application.services.ref.IContactService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private IContactService contactService;

    @PostMapping
    public ContactDto create(
            @RequestParam("name") String name,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("company") String company,
            @RequestParam("message") String message) {
        ContactDto contactDto = ContactDto.builder()
                .name(name)
                .phone(phone)
                .email(email)
                .company(company)
                .message(message)
                .build();
        return contactService.create(contactDto);
    }

    @GetMapping("/{id}/show")
    public ContactDto findById(@PathVariable Long id) {
        return contactService.findById(id);
    }

    @GetMapping
    public List<ContactDto> findAll() {
        return contactService.findAll();
    }

    @GetMapping("/search")
    public Page<ContactDto> search(CustomPageRequest pageRequest) {
        return contactService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public ContactDto update(
            @PathVariable Long id,
            @RequestParam("name") String name,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("company") String company,
            @RequestParam("message") String message) {
        ContactDto contactDto = contactService.findById(id);
        contactDto.setName(name);
        contactDto.setPhone(phone);
        contactDto.setEmail(email);
        contactDto.setCompany(company);
        contactDto.setMessage(message);
        return contactService.update(contactDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return contactService.delete(id);
    }
}

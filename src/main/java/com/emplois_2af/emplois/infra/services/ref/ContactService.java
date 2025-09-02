package com.emplois_2af.emplois.infra.services.ref;

import com.emplois_2af.emplois.application.dtos.ref.ContactDto;
import com.emplois_2af.emplois.application.mappers.ref.ContactMapper;
import com.emplois_2af.emplois.application.services.ref.IContactService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.ref.Contact;
import com.emplois_2af.emplois.infra.repositories.ref.IContactRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class ContactService implements IContactService {
    @Autowired
    private IContactRepository contactRepository;
    @Autowired
    private ContactMapper contactMapper;

    @Override
    public List<ContactDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public ContactDto findById(Long id) {
        return contactMapper.toDto(contactRepository.findById(id).orElseThrow());
    }

    @Override
    public ContactDto create(ContactDto contactDto) {
        Contact contact = Contact.builder()
                .name(contactDto.getName())
                .phone(contactDto.getPhone())
                .email(contactDto.getEmail())
                .company(contactDto.getCompany())
                .message(contactDto.getMessage())
                .build();
        return contactMapper.toDto(contactRepository.save(contact));
    }

    @Override
    public ContactDto update(ContactDto contactDto) {
        Contact contact = contactRepository.findById(contactDto.getId()).orElseThrow();
        contact.setName(contactDto.getName());
        contact.setPhone(contactDto.getPhone());
        contact.setEmail(contactDto.getEmail());
        contact.setCompany(contactDto.getCompany());
        contact.setMessage(contactDto.getMessage());
        return contactMapper.toDto(contactRepository.save(contact));
    }

    @Override
    public boolean delete(Long id) {
        contactRepository.deleteById(id);
        return true;
    }

    @Override
    public List<ContactDto> findAll() {
        return contactRepository.findAll().stream().map(contactMapper::toDto).toList();
    }

    @Override
    public Page<ContactDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return contactRepository.findAll(pageable).map(contactMapper::toDto);
    }
}

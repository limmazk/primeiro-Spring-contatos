package com.springcurso.contatos.service;

import com.springcurso.contatos.model.ContactModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ContactService {

    List<ContactModel> contacts = new ArrayList<>();


    public ContactModel create(ContactModel contactModel) {
        contactModel.setId(UUID.randomUUID());
        contacts.add(contactModel);
        return contactModel;
    }

    public List<ContactModel> listAll() {
        return contacts;
    }

    public Optional<ContactModel> findByEmail(String email) {
       var contact = this.contacts.stream().filter(c -> c.getEmail().equals(email)).findFirst();
       return contact;
    }
}

package com.springcurso.contatos.controller;

import com.springcurso.contatos.model.ContactModel;
import com.springcurso.contatos.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    ContactService contactService;

    @GetMapping("")
    public List<ContactModel> contacts() {
        return contactService.listAll();
    }

    @PostMapping("")
    public ContactModel createContact(@RequestBody ContactModel contactModel) {
        var result = contactService.create((contactModel));
        return result;
    }

    @GetMapping("/{email}")
    public ResponseEntity<?> findByEmail(@PathVariable("email") String email,
                                    @RequestParam(name = "size", required = false, defaultValue = "3") Long size) {
        System.out.println("Tamanho " + size);
        var result = contactService.findByEmail(email);
        if(result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.status(400).body("Contato não encontrado");
    }


}

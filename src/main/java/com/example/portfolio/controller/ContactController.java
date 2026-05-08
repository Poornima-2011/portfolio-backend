package com.example.portfolio.controller;
import com.example.portfolio.model.Contact;
import com.example.portfolio.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactRepository repository;

    public ContactController(ContactRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return repository.save(contact);
    }

    @GetMapping
    public java.util.List<Contact> getAllContacts() {
        return repository.findAll();
    }
}
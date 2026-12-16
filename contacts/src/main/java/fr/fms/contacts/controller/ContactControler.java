package fr.fms.contacts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import fr.fms.contacts.service.ContactService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ContactControler {
    private final ContactService contactService;

    public ContactControler(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = "size", defaultValue = "5") int size) {
        contactService.getAllContacts(page, size);
        return "index";
    }
    

}

package fr.fms.contacts.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import fr.fms.contacts.entities.Contact;
import fr.fms.contacts.service.ContactService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ContactControler {
    private final ContactService contactService;

    public ContactControler(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("contacts")
    public String contacts(Model model,
                           @RequestParam(name = "page", defaultValue = "0") int page,
                           @RequestParam(name = "size", defaultValue = "5") int size) {
        Page<Contact> contactsPage = contactService.getContactsByPage(page, size);
        model.addAttribute("contactsPage", contactsPage);
        
        return "contacts";
    }
    

}

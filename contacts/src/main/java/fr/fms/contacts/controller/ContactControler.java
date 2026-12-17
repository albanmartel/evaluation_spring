package fr.fms.contacts.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.fms.contacts.entities.Contact;
import fr.fms.contacts.service.ContactService;
import lombok.extern.slf4j.Slf4j;

/* Importation de lorem ipsum */
import com.thedeanda.lorem.Lorem;
import com.thedeanda.lorem.LoremIpsum;

@Slf4j
@Controller
public class ContactControler {
    private final ContactService contactService;

    public ContactControler(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(required = false) String filtre) {
        Lorem lorem = LoremIpsum.getInstance();
        model.addAttribute("loremIpsum", lorem.getParagraphs(2, 4));
        log.info("Requête GET reçue sur /index (filtre={})", filtre);

        return "index";
    }

    @GetMapping("/contact")
    public String contact(Model model,
                          @RequestParam(required = false) String filtre) {
        Lorem lorem = LoremIpsum.getInstance();
        model.addAttribute("loremIpsum", lorem.getParagraphs(2, 4));
        log.info("Requête GET reçue sur /contact (filtre={})", filtre);

        return "contact";
    }

    @GetMapping("/category")
    public String category(Model model,
                           @RequestParam(required = false) String filtre) {
        Lorem lorem = LoremIpsum.getInstance();
        model.addAttribute("loremIpsum", lorem.getParagraphs(2, 4));
        log.info("Requête GET reçue sur /category (filtre={})", filtre);

        return "category";
    }

    @GetMapping("/categories")
    public String categories(Model model,
                             @RequestParam(required = false) String filtre) {
        Lorem lorem = LoremIpsum.getInstance();
        model.addAttribute("loremIpsum", lorem.getParagraphs(2, 4));
        log.info("Requête GET reçue sur /categoris (filtre={})", filtre);

        return "categories";
    }

    @GetMapping("/contacts")
    public String contacts(Model model,
                           @RequestParam(name = "page", defaultValue = "0") int page,
                           @RequestParam(name = "size", defaultValue = "10") int size) {
        log.info("Requête GET reçue sur /contacts (page={}) (size={})", page, size);
        if (page < 0){
            page = 0;
        }
        Page<Contact> contactsPage = contactService.getContactsByPage(page, size);
        model.addAttribute("contactsPage", contactsPage);

        return "contacts";
    }
}

package fr.fms.contacts.service;

import fr.fms.contacts.dao.ContactRepository;
import fr.fms.contacts.entities.Contact;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CreateData{

    private final ContactRepository contactRepository;

    public CreateData(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public void runInit() {
        log.info("Démarrage de la création de données pour la BD"); 
        Contact contact = new Contact("Bertrand", "Claire");
        contact.setAddress("27 Rue de la Paix 75012 Paris, France");
        contact.setMail("claire.bertrand@example.com");
        contact.setTelephone("+33 05 18 34 73 84");
        contactRepository.save(contact);
        log.info("Fin de la création de données pour la BD");
    }
}

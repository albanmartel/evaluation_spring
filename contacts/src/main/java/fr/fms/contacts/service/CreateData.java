package fr.fms.contacts.service;

import org.springframework.stereotype.Component;

import fr.fms.contacts.dao.ContactRepository;
import fr.fms.contacts.entities.Contact;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class CreateData{

    private final ContactRepository contactRepository;

    public CreateData(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public void runInit() {
        log.info("Démarrage de la création de données pour la BD");

        Contact c1 = new Contact("Bertrand", "Claire");
        c1.setAddress("27 Rue de la Paix 75012 Paris, France");
        c1.setMail("claire.bertrand@example.com");
        c1.setTelephone("+33 05 18 34 73 84");
        contactRepository.save(c1);

        Contact c2 = new Contact("Dejean", "Jade");
        c2.setAddress("103, Avenue de la Mairie 21000 Dijon, France");
        c2.setTelephone("06 75 92 36 13");
        contactRepository.save(c2);

        Contact c3 = new Contact("Leroy", "Léo");
        c3.setAddress("150 Place Marcel Pagnol, 31684 Montpellier, France");
        c3.setTelephone("06 75 92 36 99");
        contactRepository.save(c3);

        Contact c4 = new Contact("Lambert", "Marine");
        c4.setAddress("152 Chemin du Commerce, 44516 Nantes, France");
        c4.setTelephone("04 38 28 20 65");
        contactRepository.save(c4);

        Contact c5 = new Contact("Lambert", "Hugo");
        c5.setAddress("78 Avenue des Fleurs,  06281 Nice, France");
        c5.setTelephone("01 55 44 15 53");
        contactRepository.save(c5);

        Contact c6 = new Contact("David", "Gabriel");
        c6.setAddress("120 Boulevard du Général de Gaulle 49307 Angers, France");
        c6.setTelephone("03 49 66 45 13");
        contactRepository.save(c6);

        Contact c7 = new Contact("Mercier", "Arthur");
        c7.setAddress("83 Chemin de la Paix, 75809 Paris, France");
        c7.setTelephone("01 63 96 86 96");
        contactRepository.save(c7);

        Contact c8 = new Contact("Simon", "Emma");
        c8.setAddress("57 rue Pasteur, 75027 Paris, France");
        c8.setTelephone("+33 6 15 31 45 15");
        c8.setMail("simone1971@gmail.com");
        contactRepository.save(c8);

        Contact c9 = new Contact("Rousseau", "Lucie");
        c9.setAddress("114 rue Voltaire, 59147 Lille, France");
        c9.setTelephone("+33 7 13 56 22 61");
        c9.setMail("lucie.rous41@outlook.fr");
        contactRepository.save(c9);

        log.info("Fin de la création de données pour la BD");
    }
}

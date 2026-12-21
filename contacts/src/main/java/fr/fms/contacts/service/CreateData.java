package fr.fms.contacts.service;

import org.springframework.stereotype.Component;

import fr.fms.contacts.dao.ContactRepository;
import fr.fms.contacts.dao.CategoryRepository;
import fr.fms.contacts.entities.Contact;
import fr.fms.contacts.entities.Category;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class CreateData{

    private final ContactRepository contactRepository;

    private final CategoryRepository categoryRepository;

    public CreateData(ContactRepository contactRepository, CategoryRepository categoryRepository) {
        this.contactRepository = contactRepository;
        this.categoryRepository = categoryRepository;
    }

    public void runInit() {
        log.info("Démarrage de la création de données pour la BD");
        Category professionalCategory = new Category("Professional",
                "Contacts related to work, including colleagues, clients, business partners, and professional service providers.");
        Category privateCategory = new Category("Private",
                "Personal contacts, such as family members, friends, and other people you know outside of work."
        );
        categoryRepository.save(professionalCategory);
        categoryRepository.save(privateCategory);
        Contact c01 = new Contact("Olivier", "Tarta");
        c01.setAddress("119 chemin des Données Fictives, 85000 La Roche-sur-Yon, France");
        c01.setMail("olivier.tarta@msn.com");
        c01.setTelephone("+33 07 89 54 12 78");
        c01.setCategory(professionalCategory);
        contactRepository.save(c01);

        Contact c02 = new Contact("Sabrina", "Loulou");
        c02.setAddress("118 impasse des Fixtures, 27000 Evreux, France");
        c02.setMail("sabrina.loulou@gandhi.com");
        c02.setTelephone("07 89 54 12 78");
        c02.setCategory(professionalCategory);
        contactRepository.save(c02);

        Contact c03 = new Contact("Paco", "Rabanne");
        c03.setAddress("133 rue des Tests, 76600 Le Havre, France");
        c03.setMail("sabrina.loulou@gandhi.com");
        c03.setTelephone("06 89 54 12 78");
        c02.setCategory(privateCategory);
        contactRepository.save(c03);

        Contact c04 = new Contact("Stella", "Dornut");
        c04.setAddress("59 place du Prototype, Bâtiment Test C, 59100 Roubaix, France");
        c04.setMail("stella.dornut@hotmail.com");
        c04.setTelephone("04 89 54 12 78");
        c04.setCategory(privateCategory);
        contactRepository.save(c04);

        Contact c05 = new Contact("Kevin", "Degree");
        c05.setAddress("59 place du Prototype, 97400 Saint-Denis, La Réunion, France");
        c05.setMail("kevin.degret@frostmail.com");
        c05.setTelephone("01 74 41 28 78");
        contactRepository.save(c05);

        Contact c06 = new Contact("Eve", "Adam");
        c06.setAddress("88 allée de la libération, 93300 Vincennes, France");
        c06.setMail("eve.adam@numericable.fr");
        c06.setTelephone("01 04 01 28 08");
        c06..setCategory(professionalCategory);
        contactRepository.save(c06);

        Contact c1 = new Contact("Bertrand", "Claire");
        c1.setAddress("168 boulevard des Exemples, France");
        c1.setMail("claire.bertrand@example.com");
        c1.setTelephone("+33 05 18 34 73 84");
        contactRepository.save(c1);

        Contact c2 = new Contact("Dejean", "Jade");
        c2.setAddress("103, Avenue de la Mairie 21000 Dijon, France");
        c2.setTelephone("06 75 92 36 13");
        c2.setMail("jade.dejean@example.com");
        contactRepository.save(c2);

        Contact c3 = new Contact("Leroy", "Léo");
        c3.setAddress("150 Place Marcel Pagnol, 31684 Montpellier, France");
        c3.setTelephone("06 75 92 36 99");
        c3.setMail("leo.leroy.montpellier@aol.com");
        c3.setCategory(privateCategory);
        contactRepository.save(c3);

        Contact c4 = new Contact("Lambert", "Marine");
        c4.setAddress("152 Chemin du Commerce, 44516 Nantes, France");
        c4.setMail("marine.lambert@yahoo.com");
        c4.setTelephone("04 38 28 20 65");
        c5.setCategory(privateCategory);
        contactRepository.save(c4);

        Contact c5 = new Contact("Lambert", "Hugo");
        c5.setAddress("78 Avenue des Fleurs,  06281 Nice, France");
        c5.setMail("hugo.lambert@mairie-de-nice.fr");
        c5.setTelephone("01 55 44 15 53");
        c5.setCategory(privateCategory);
        contactRepository.save(c5);

        Contact c6 = new Contact("David", "Gabriel");
        c6.setAddress("120 Boulevard du Général de Gaulle 49307 Angers, France");
        c6.setMail("david.gabriel@wanadoo.fr");
        c6.setTelephone("03 49 66 45 13");
        c6.setCategory(professionalCategory);
        contactRepository.save(c6);

        Contact c7 = new Contact("Mercier", "Arthur");
        c7.setAddress("83 Chemin de la Paix, 75809 Paris, France");
        c7.setMail("arthur.mercier@sfr.fr");
        c7.setTelephone("01 63 96 86 96");
        contactRepository.save(c7);

        Contact c8 = new Contact("Simon", "Emma");
        c8.setAddress("57 rue Pasteur, 75027 Paris, France");
        c8.setTelephone("+33 6 15 31 45 15");
        c8.setMail("simone1971@gmail.com");
        c8.setCategory(professionalCategory);
        contactRepository.save(c8);

        Contact c9 = new Contact("Rousseau", "Lucie");
        c9.setAddress("114 rue Voltaire, 59147 Lille, France");
        c9.setTelephone("+33 7 13 56 22 61");
        c9.setMail("lucie.rous41@outlook.fr");
        contactRepository.save(c9);

        Contact c10 = new Contact("Isaac", "Newton");
        c10.setAddress("1 place Jules Gesde, 92999 Clichy, France");
        c10.setTelephone("+44 1 41 06 78 79");
        c10.setMail("isaac.newton@apple.uk");
        c10.setCategory(professionalCategory);
        contactRepository.save(c10);

        Contact c11 = new Contact("Alice", "Caroll");
        c11.setAddress("The Liddell Building, 58-60 Iffley Road, Oxford, OX4 1EQ, United Kingdom.");
        c11.setTelephone("+44 01866 206999");
        c11.setMail("alice.caroll@unilocal.co.uk");
        contactRepository.save(c11);

        Contact c12 = new Contact("Cài", "Lù");
        c12.setAddress("Cité impérial Nord de la place  Tian'anmen, Pekin, Chine");
        c12.setTelephone("+86 38 41 06 78 79");
        c12.setMail("cai.lu@old.imperial.china.cn");
        contactRepository.save(c12);

        Contact c13 = new Contact("Marie", "Curie");
        c13.setAddress("12 rue des Étoiles, Ville-Imaginaire");
        c13.setTelephone("+00 000 000 001");
        c13.setMail("marie.curie@example.com");
        c13.setCategory(professionalCategory);
        contactRepository.save(c13);

        Contact c14 = new Contact("Simone", "de Beauvoir");
        c14.setAddress("8 avenue des Lettres, Ville-Imaginaire");
        c14.setTelephone("+00 000 000 002");
        c14.setMail("simone.debeauvoir@example.com");
        contactRepository.save(c14);

        Contact c15 = new Contact("Christophus", "Colombus");
        c15.setAddress("25 place des Navigateurs, Ville-Imaginaire");
        c15.setTelephone("+00 000 000 003");
        c15.setMail("christophus.colombus@example.com");
        contactRepository.save(c15);

        Contact c16 = new Contact("Lady", "Diana");
        c16.setAddress("4 allée des Roses, Ville-Imaginaire");
        c16.setTelephone("+00 000 000 004");
        c16.setMail("lady.diana@example.com");
        contactRepository.save(c16);

        Contact c17 = new Contact("Albert", "Einstein");
        c17.setAddress("19 rue de la Relativité, Ville-Imaginaire");
        c17.setTelephone("+00 000 000 005");
        c17.setMail("albert.einstein@example.com");
        contactRepository.save(c17);

        Contact c18 = new Contact("Françoise", "d'Aubigné");
        c18.setAddress("3 chemin du Grand Siècle, Ville-Imaginaire");
        c18.setTelephone("+00 000 000 006");
        c18.setMail("francoise.aubigne@example.com");
        contactRepository.save(c18);

        Contact c19 = new Contact("Léonard", "de Vinci");
        c19.setAddress("16 boulevard des Inventeurs, Ville-Imaginaire");
        c19.setTelephone("+00 000 000 007");
        c19.setMail("leonard.devincі@example.com");
        contactRepository.save(c19);

        Contact c20 = new Contact("Nelson", "Mandela");
        c20.setAddress("7 rue de la Liberté, Ville-Imaginaire");
        c20.setTelephone("+00 000 000 008");
        c20.setMail("nelson.mandela@example.com");
        contactRepository.save(c20);

        Contact c21 = new Contact("Ada", "Lovelace");
        c21.setAddress("11 avenue des Algorithmes, Ville-Imaginaire");
        c21.setTelephone("+00 000 000 009");
        c21.setMail("ada.lovelace@example.com");
        contactRepository.save(c21);

        Contact c22 = new Contact("Charles", "Darwin");
        c22.setAddress("2 impasse des Galápagos, Ville-Imaginaire");
        c22.setTelephone("+00 000 000 010");
        c22.setMail("charles.darwin@example.com");
        contactRepository.save(c22);

        log.info("Fin de la création de données pour la BD");
    }
}

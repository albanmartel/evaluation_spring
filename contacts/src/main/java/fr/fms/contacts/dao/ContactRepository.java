package fr.fms.contacts.dao;

import fr.fms.contacts.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    
    // find a contact by its first and second name
    Optional<Contact> findByFirstNameAndSecondName(String firstName, String secondName);

    // find a contact by contraining part of its first name ignoring case
    Optional<Contact> findByFirstNameIgnoreCaseContaining(String firstName);

    // find a contact by his ID
    Optional<Contact> findById(Long id);

    // find all contacts containing a part of their mail address
    List<Contact> findByMailIgnoreCaseContaining(String mail);

    // find all contacts containing a part of their address
    List<Contact> findByAddressIgnoreCaseContaining(String address);

    // find all contacts order by first name and second name
    List<Contact> findAllByOrderByFirstNameAscSecondNameAsc();

    //find all contacts containing a part of their telephone number
    List<Contact> findByTelephoneContaining(String telephone);

    //delete a contact by its first and second name
    void deleteByFirstNameAndSecondName(String firstName, String secondName);

    //delete a contact by its ID
    void deleteById(Long id);

    // check if a contact exists by its first and second name
    boolean existsByFirstNameAndSecondName(String firstName, String secondName);

    // check if a contact exists by its ID
    boolean existsById(Long id);

}

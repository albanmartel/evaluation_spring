package fr.fms.contacts.dao;

import fr.fms.contacts.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    // find all
    Page<Contact> findAll(Pageable pageable);

    // Finds contacts whose first name contains the given the given text, ignoring case.
    Page<Contact> findByFirstNameIgnoreCaseContaining(String firstName, Pageable pageable)

    // Finds contacts whose second name contains the given the given text, ignoring case.
    Page<Contact> findBySecondNameIgnoreCaseContaining(String secondName, Pageable pageable )
    
    // find a contact by its first and second name
    Optional<Contact> findByFirstNameAndSecondName(String firstName, String secondName);

    // find a contact by his ID
    Optional<Contact> findById(Long id);

    // find all contacts containing a part of their mail address
    Page<Contact> findByMailIgnoreCaseContaining(String mail, Pageable page);

    // find all contacts containing a part of their address
    Page<Contact> findByAddressIgnoreCaseContaining(String address, Pageable page);

    // find all contacts order by first name and second name
    Page<Contact> findAllByOrderByFirstNameAscSecondNameAsc(Pageable page)

    //find all contacts containing a part of their telephone number
    Page<Contact> findByTelephoneContaining(String telephone, Pageable page);

    //delete a contact by its first and second name
    void deleteByFirstNameAndSecondName(String firstName, String secondName)

    //delete a contact by its ID
    void deleteById(Long id);

    // check if a contact exists by its first and second name
    boolean existsByFirstNameAndSecondName(String firstName, String secondName);

    // check if a contact exists by its ID
    boolean existsById(Long id);

}

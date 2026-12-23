package fr.fms.contacts.dao;

import fr.fms.contacts.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.List;


public interface ContactRepository extends JpaRepository<Contact, Long> {

    /**
     * Finds contacts whose first name contains the given text, ignoring case.
     *
     * @param firstName text to search for in the first name
     * @param pageable  pagination and sorting information
     * @return a page of matching contacts
     */
    Page<Contact> findByFirstNameIgnoreCaseContaining(String firstName, Pageable pageable);

    /**
     * Finds contacts whose second name contains the given text, ignoring case.
     *
     * @param secondName text to search for in the second name
     * @param pageable   pagination and sorting information
     * @return a page of matching contacts
     */
    Page<Contact> findBySecondNameIgnoreCaseContaining(String secondName, Pageable pageable);

    /**
     * Finds a contact by its first and second name.
     *
     * @param firstName  contact first name
     * @param secondName contact second name
     * @return an {@link Optional} containing the matching contact, or empty if not found
     */
    Optional<Contact> findByFirstNameAndSecondName(String firstName, String secondName);

    /**
     * Finds a contact by its ID.
     *
     * @param id contact identifier
     * @return an {@link Optional} containing the matching contact, or empty if not found
     */
    Optional<Contact> findById(Long id);

    /**
     * Finds all contacts containing a part of their mail address, ignoring case.
     *
     * @param mail part of the email address to search for
     * @param page pagination and sorting information
     * @return a page of matching contacts
     */
    Page<Contact> findByMailIgnoreCaseContaining(String mail, Pageable page);

    /**
     * Finds all contacts containing a part of their address, ignoring case.
     *
     * @param address part of the address to search for
     * @param page pagination and sorting information
     * @return a page of matching contacts
     */
    Page<Contact> findByAddressIgnoreCaseContaining(String address, Pageable page);

    /**
     * Finds all contacts ordered by first name and second name ascending.
     *
     * @param page pagination and sorting information
     * @return a page of sorted contacts
     */
    Page<Contact> findAllByOrderByFirstNameAscSecondNameAsc(Pageable page);

    /**
     * Finds all contacts containing a part of their telephone number.
     *
     * @param telephone part of the telephone number to search for
     * @param page      pagination and sorting information
     * @return a page of matching contacts
     */
    Page<Contact> findByTelephoneContaining(String telephone, Pageable page);

    /**
     * Finds all contacts that are members of a category.
     *
     * @param categoryId identifier of the category
     * @param pageable   pagination and sorting information
     * @return a page of contacts belonging to the category
     */
    @Query("SELECT c FROM Contact c WHERE c.category.idCategory = :categoryId")
    Page<Contact> findByCategoryId(@Param("categoryId") Long categoryId, Pageable pageable);

    /**
     * Deletes a contact by its first and second name.
     *
     * @param firstName  contact first name
     * @param secondName contact second name
     */
    void deleteByFirstNameAndSecondName(String firstName, String secondName);

    /**
     * Deletes a contact by its ID.
     *
     * @param id contact identifier
     */
    void deleteById(Long id);

    /**
     * Checks whether a contact exists with the given first and second name.
     *
     * @param firstName  contact first name
     * @param secondName contact second name
     * @return {@code true} if a matching contact exists, {@code false} otherwise
     */
    boolean existsByFirstNameAndSecondName(String firstName, String secondName);

    /**
     * Checks whether a contact exists with the given ID.
     *
     * @param id contact identifier
     * @return {@code true} if a matching contact exists, {@code false} otherwise
     */
    boolean existsById(Long id);
}

package fr.fms.contacts.service;

import fr.fms.contacts.dao.ContactRepository;
import fr.fms.contacts.entities.Contact;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

// To use Logger
@Slf4j
@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    /**
     * Retrieve a list of contacts using the Java List collection
     *
     * @return a Java List collection containing the contacts
     */
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    /**
     * Retrieve a contact by its ID
     * @param id the ID of the contact to retrieve
     * @return the contact with the specified ID
     */
    public Optional<Contact> getContactById(Long id) {
        return contactRepository.findById(id);
    }

    /**
     * Retrieves a page of contacts, sorted by first name and then by second name in ascending order.
     *
     * @param page the zero-based page number
     * @param size the number of contacts per page
     * @return a Spring Data Page containing the contacts for the requested page
     */
    public Page<Contact> getContactsByPage(int page, int size) {
        return contactRepository.findAll(PageRequest.of(page, size, Sort.by("firstName").ascending().and(Sort.by("secondName").ascending())));
    }

    /**
     * Retrieves a page of contacts whose first name contains the given text, ignoring case.
     *
     * @param firstName the text to search for in the first name
     * @param page      the zero-based page number
     * @param size      the number of contacts per page
     * @return a Spring Data Page containing the matching contacts for the requested page
     */
    public Page<Contact> getContactsByFirstName(String firstName, int page, int size) {
        return contactRepository.findByFirstNameIgnoreCaseContaining(firstName, PageRequest.of(page, size, Sort.by("firstName").ascending().and(Sort.by("secondName").ascending())));
    }

    /**
     * Retrieves a page of contacts whose second name contains the given text, ignoring case.
     *
     * @param secondName the text to search for in the second name
     * @param page       the zero-based page number
     * @param size       the number of contacts per page
     * @return a Spring Data Page containing the matching contacts for the requested page
     */
    public Page<Contact> getContactsBySecondName(String secondName, int page, int size) {
        return contactRepository.findBySecondNameIgnoreCaseContaining(secondName, PageRequest.of(page, size, Sort.by("firstName").ascending().and(Sort.by("secondName").ascending())));
    }

    /**
     * Retrieves a page of contacts whose email contains the given text, ignoring case.
     *
     * @param mail the text to search for in the email
     * @param page the zero-based page number
     * @param size the number of contacts per page
     * @return a Spring Data Page containing the matching contacts for the requested page
     */
    public Page<Contact> getContactsByMail(String mail, int page, int size) {
        return contactRepository.findByMailIgnoreCaseContaining(mail, PageRequest.of(page, size, Sort.by("firstName").ascending().and(Sort.by("secondName").ascending())));
    }

    /**
     * Retrieves a page of contacts whose address contains the given text, ignoring case.
     *
     * @param address the text to search for in the address
     * @param page    the zero-based page number
     * @param size    the number of contacts per page
     * @return a Spring Data Page containing the matching contacts for the requested page
     */
    public Page<Contact> getContactsByAddress(String address, int page, int size) {
        return contactRepository.findByAddressIgnoreCaseContaining(address, PageRequest.of(page, size, Sort.by("firstName").ascending().and(Sort.by("secondName").ascending())));
    }

    /**
     * Retrieves a page of contacts whose telephone number contains the given text.
     * 
     * @param telephone the text to search for in the telephone number
     * @param page      the zero-based page number
     * @param size      the number of contacts per page
     * @return a Spring Data Page containing the matching contacts for the requested page   
     */
    public Page<Contact> getContactsByTelephone(String telephone, int page, int size) {
        return contactRepository.findByTelephoneContaining(telephone, PageRequest.of(page, size, Sort.by("firstName").ascending().and(Sort.by("secondName").ascending())));
    }

    /** Delete a contact by ID 
     * 
     * @param id the ID of the contact to delete
     */
    @Transactional
    public void deleteContactById(Long id) {
        if (contactRepository.existsById(id)) {
            contactRepository.deleteById(id);
        } else {
            log.error("Attempted to delete non-existent contact with ID: {}", id);
        }
    }

    /** 
     * Delete a contact by first and second name
     * 
     * @param firstName the first name of the contact to delete
     * @param secondName the second name of the contact to delete
     */
    @Transactional
    public void deleteContactByFirstAndSecondName(String firstName, String secondName) {
        if (contactRepository.existsByFirstNameAndSecondName(firstName, secondName)) {
            contactRepository.deleteByFirstNameAndSecondName(firstName, secondName);
        } else {
            log.error("Attempted to delete non-existent contact with first name: {} and second name: {}", firstName, secondName);
            throw new IllegalArgumentException("Impossible to delete non-existent contact");
        }
    }

    /**
     * Creates a new contact in the database.
     * 
     * @param contact the contact to create
     */
    @Transactional
    public Contact createContact(Contact contact){
        if (contactRepository.existsByFirstNameAndSecondName(contact.getFirstName(), contact.getSecondName())) {
            log.error("Attempted to create a contact that already exists with first name: {} and second name: {}", contact.getFirstName(), contact.getSecondName());
            throw new IllegalArgumentException("Contact already exists");
        }
        return contactRepository.save(contact);
    }

    /**
     * Updates an existing contact in the database.
     *
     * @param contact the contact to update
     * @return the updated contact
     */
    @Transactional
    public Contact updateContact(Long id, Contact formData) {
        if (id == null) {
            throw new IllegalArgumentException("Contact ID must not be null");
        }

        Contact existing = contactRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Attempted to update non-existent contact with ID: {}", id);
                    return new IllegalArgumentException("Contact does not exist");
                });

        existing.setFirstName(formData.getFirstName());
        existing.setSecondName(formData.getSecondName());
        existing.setMail(formData.getMail());
        existing.setTelephone(formData.getTelephone());
        existing.setAddress(formData.getAddress());
        existing.setNotes(formData.getNotes());

        // Do not alter existing.getCategory() if the form does not change it
        // If you add a category selector:
        if (formData.getCategory() != null) {
            existing.setCategory(formData.getCategory());
        }

        return existing; // automatic flush at the end of @Transactional (or save if necessary)
    }
}

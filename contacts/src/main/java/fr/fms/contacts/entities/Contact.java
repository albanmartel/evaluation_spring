package fr.fms.contacts.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * This entity is an instance of a class that will be persistent
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contact {

    /**
     * Primary key generated automatically by the database using identity columns.
     */
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    /**
     * The surname
     */
    private String secondName;

    /**
     * The First name
     */
    private String firstName;

    /**
     * The address mail
     */
    private String mail;

    /**
     * the contact’s address
     */
    private String address;

    /**
     * notes for writing thoughts
     */
    private String notes;
}

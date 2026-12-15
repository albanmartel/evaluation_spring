package fr.fms.contacts.entities;

import org.jetbrains.annotations.NotNull;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * This entity is an instance of a class that will be persistent
 */
@Entity
@Table(name = "contacts",
    uniqueConstraints = @UniqueConstraint(name = "uk_contact_second_first_name", columnNames = {"firstName", "secondName"})
)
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
    @NotNull
    private String secondName;

    /**
     * The First name
     */
    @NotNull
    private String firstName;

    /**
     * The address mail
     */
    private String mail;

    /**
     * the contact’s address
     */
    @Column(nullable = true)
    private String address;

    /**
     * the contact’s telephone
     */
    @Column(nullable = true)
    private String telephone;

    /**
     * notes for writing thoughts
     * Specific annotation to ask hibernate to have a TEXT SQL type in the column
     */
    @Column(columnDefinition = "TEXT", nullable = true)
    private String notes;
}

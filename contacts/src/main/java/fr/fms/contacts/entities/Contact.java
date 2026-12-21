package fr.fms.contacts.entities;

import jakarta.validation.constraints.NotBlank;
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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * category foreign key column in the Article table
     *
     * @ManyToOne:
     * indicates that multiple Article entities (Many)
     * can reference a single Category entity (One).
     * This is the relationship defined on the
     * side of the table containing the foreign key.
     *
     */
    @ManyToOne
    @JoinColumn(name = "idCategory", nullable = true)
    private Category category;

    /**
     * The surname
     */
    @NotBlank(message = "Le nom est obligatoire")
    private String secondName;

    /**
     * The First name
     */
    @NotBlank(message = "Le prénom est obligatoire")
    private String firstName;

    /**
     * The address mail
     */
    @Column(nullable = true)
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

    public Contact(String firstName, String secondName) {
        this.secondName = secondName;
        this.firstName = firstName;
    }
}

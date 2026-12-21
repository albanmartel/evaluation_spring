package fr.fms.contacts.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
/**
 * @Data includes
 *       @Getter, @Setter, @ToString, @EqualsAndHashCode
 *       and @RequiredArgsConstructor.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Category {

    /**
     * category id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCategory")
    private Long idCategory;

    /**
     * category name
     */
    @Column(name = "nameCategory", nullable = false, unique = true, length = 100)
    private String nameCategory;

    /**
     * category description
     */
    @Column(name = "descriptionCategory", columnDefinition = "TEXT")
    private String descriptionCategory;

    /**
     * active or inactive status of the category.
     *
     * Setting a category to ‘inactive’ is useful
     * for continuing to view past orders
     * that refer to it, even if
     * that product category is no longer in stock.
     */
    @Column(nullable = false)
    private boolean active = true;

    public Category(String name) {
        this.nameCategory = name;
    }

    public Category(String name, String description) {
        this.nameCategory = name;
        this.descriptionCategory = description;
    }
}

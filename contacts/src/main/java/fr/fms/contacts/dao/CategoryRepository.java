package fr.fms.contacts.dao;

import fr.fms.contacts.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    /**
     * Searches for a category whose name exactly matches the provided value.
     *
     * @param name the exact category name to match
     * @return the matching category, or {@code null} if none is found
     */
    Category findByNameCategory(String name);

    /**
     * Searches for a category whose name contains the specified value.
     *
     * @param name the substring to search for within category names
     * @return a matching category, or {@code null} if none is found
     */
    Category findByNameCategoryContains(String name);

    /**
     * Searches for a category by its identifier.
     *
     * @param id the category identifier
     * @return an {@link Optional} containing the matching category, or empty if none is found
     */
    Optional<Category> findByIdCategory(long id);

    /**
     * Retrieves all categories ordered by name in ascending alphabetical order.
     *
     * @return the list of categories sorted alphabetically from A to Z
     */
    List<Category> findAllByOrderByNameCategoryAsc();

    /**
     * Retrieves all categories ordered by name in descending alphabetical order.
     *
     * @return the list of categories sorted in reverse alphabetical order
     */
    List<Category> findAllByOrderByNameCategoryDesc();

    /**
     * Checks whether a category with the given name exists, ignoring case.
     *
     * @param name the category name to check
     * @return {@code true} if a matching category exists, {@code false} otherwise
     */
    boolean existsByNameCategoryIgnoreCase(String name);

    /**
     * Checks whether a category with the given identifier exists.
     *
     * @param id the category identifier to check
     * @return {@code true} if a matching category exists, {@code false} otherwise
     */
    boolean existsByIdCategory(Long id);

    /**
     * Retrieves a category matching the given name, ignoring case.
     *
     * @param name the category name to search for
     * @return an {@link Optional} containing the matching category, or empty if none is found
     */
    Optional<Category> findByNameCategoryIgnoreCase(String name);

    /**
     * Deactivates a category by setting its active status to false.
     *
     * @param id the identifier of the category to deactivate
     * @return the number of updated rows (1 if deactivated, 0 if not found)
     */
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Category c SET c.active = false WHERE c.idCategory = :id")
    int deactivateById(@Param("id") Long id);

}

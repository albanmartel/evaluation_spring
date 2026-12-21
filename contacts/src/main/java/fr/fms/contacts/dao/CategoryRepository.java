package fr.fms.contacts.dao;

import fr.fms.contacts.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Searches for a category whose name exactly matches the provided value.
    Category findByNameCategory(String Name);

    // Searches for a category whose name contains the specified value.
    Category findByNameCategoryContains(String Name);

    // Searches for a category by its ID.
    // “Optional” accounts for the case where no category matches.
    Optional<Category> findByIdCategory(long id);

    // Find all By Name alphabetical order
    List<Category> findAllByOrderByNameCategoryAsc();

    // Find all By Name reverse alphabetical order
    List<Category> findAllByOrderByNameCategoryDesc();

    // return if a corresponding name category exists, case is ignore
    boolean existsByNameCategoryIgnoreCase(String name);

    // return if a corresponding id category exists
    boolean existsByIdCategory(Long id);

    // return the category corresponding to a name, case is ignore in the name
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

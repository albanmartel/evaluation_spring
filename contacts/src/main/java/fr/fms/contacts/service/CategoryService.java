package fr.fms.contacts.service;

import fr.fms.contacts.dao.CategoryRepository;
import fr.fms.contacts.entities.Category;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * Retrieve a list of categories using the Java List collection.
     *
     * @return a list of categories
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Retrieves a paginated list of categories sorted alphabetically by name.
     *
     * @param page zero-based page index to retrieve
     * @param size number of categories per page
     * @return a {@link Page} of {@link Category} entities matching the requested slice
     */
    public Page<Category> getCategoriesByPage(int page, int size) {
        return categoryRepository.findAll(
                PageRequest.of(page, size, Sort.by("nameCategory").ascending())
        );
    }

    /**
     * Retrieves a category by its identifier.
     *
     * @param id the identifier of the category to retrieve
     * @return an {@link Optional} containing the matching category, or empty if none is found
     */
    public Optional<Category> getById(Long id){
        return categoryRepository.findById(id);
    }
}
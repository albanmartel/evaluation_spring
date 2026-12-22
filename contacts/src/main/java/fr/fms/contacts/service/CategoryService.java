package fr.fms.contacts.service;

import fr.fms.contacts.dao.CategoryRepository;
import fr.fms.contacts.entities.Category;
import groovy.util.logging.Slf4j;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    /**
     * Retrieve a list of categories using the Java List collection
     *
     * @return a list of Categories
     */
    public List<Category> getAllCategories() { return categoryRepository.findAll();}

}

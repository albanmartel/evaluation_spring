package fr.fms.contacts.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import fr.fms.contacts.entities.Category;
import fr.fms.contacts.entities.Contact;
import fr.fms.contacts.service.ContactService;
import fr.fms.contacts.service.CategoryService;
import lombok.extern.slf4j.Slf4j;

/* Importation de lorem ipsum */
import com.thedeanda.lorem.Lorem;
import com.thedeanda.lorem.LoremIpsum;

import java.util.Optional;

@Slf4j
@Controller
public class ContactControler {
    private final ContactService contactService;

    private final CategoryService categoryService;

    public ContactControler(ContactService contactService, CategoryService categoryService) {
        this.contactService = contactService;
        this.categoryService = categoryService;
    }

    /**
     * Displaying the index
     *
     * @param model  the model used to pass data to the view
     * @param filtre an optional filter parameter
     * @return the name of the view to render
     */
    @GetMapping("/index")
    public String index() {
        log.info("Requête GET ViewIndex reçue sur /index");
        return "index";
    }

    /**
     * Redirects the root URL to the contacts list page.
     *
     * @return a redirect instruction to {@code /contacts}
     */
    @GetMapping("/")
    public String home(){
        log.info("Requête GET ViewRootUrl reçue sur / redirection vers /index");
        return "redirect:/index";
    }

    /**
     * Displays the contact page and, if an ID is provided, loads the
     * corresponding contact into the model.
     *
     * @param model the model used to pass attributes to the view
     * @param id    the optional ID of the contact to load
     * @return the name of the view to render
     */
    @GetMapping("/contact")
    public String contact(Model model,
                          @RequestParam(name = "id", required = false) Long id) {
        if (id != null) {
            contactService.getContactById(id)
                    .ifPresent(foundContact ->
                            model.addAttribute("contact", foundContact));
            log.info("Requête GET ViewContact reçue sur /contact (id={})", id);
            model.addAttribute("id", id);
            return "contact";
        } if (!model.containsAttribute("contact")) {
            log.info("Requête GET ContactForm reçue sur /contact (id={})", id);
            model.addAttribute("contact", new Contact());
        }
        return "addcontact";
    }

    /**
     * Displays the contact identify by it's Id
     *
     * @param model the model used to pass attributes to the view
     * @param id the ID of the contact to display and modify
     * @return the name of the view to render
     */
    @GetMapping("/updatecontact/{id}")
    public String getupdateContact(
            @PathVariable Long id,
            Model model){
        log.info("Requête Get ViewUpdateForm reçue sur /updatecontact?id={}", id);
        Contact contact = contactService.getContactById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact introuvable"));
        model.addAttribute("contact", contact);
        model.addAttribute("id", id);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "updatecontact";
    }

    /**
     * Displays the category identified by the supplied ID, or the creation form when no ID is provided.
     *
     * @param model the model used to pass attributes to the view
     * @param id the optional ID of the category to display and manage
     * @return the name of the view to render
     */
    @GetMapping("/category")
    public String category(Model model,
                           @RequestParam(name = "id", required = false) Long id) {
        if (id != null) {
            categoryService.getById(id)
                    .ifPresent(foundCategory -> model.addAttribute("category", foundCategory));
            log.info("Requête GET ViewCategory reçue sur /category (id={})", id);
            model.addAttribute("id", id);
            return "category";
        }
        if (!model.containsAttribute("category")) {
            log.info("Requête GET CategoryForm reçue sur /category");
            model.addAttribute("category", new Category());
        }
        return "addcategory";
    }

    /**
     * Displays the list of categories, optionally filtered by the supplied value.
     *
     * @param model the model used to pass attributes to the view
     * @param filtre the optional filter used to select categories to display
     * @return the name of the view to render
     */
    @GetMapping("/categories")
    public String categories(Model model,
                             @RequestParam(name = "page", defaultValue = "0") int page,
                             @RequestParam(name = "size", defaultValue = "10") int size) {
        log.info("Requête GET ListCategories reçue sur /categories (page={}) (size={})", page, size);
        if (page < 0) {
            page = 0;
        }
        Page<Category> categoriesPage = categoryService.getCategoriesByPage(page, size);
        model.addAttribute("categoriesPage", categoriesPage);

        return "categories";
    }

    /**
     * Create a category from submitted form data and redirects to its detail page.
     *
     * @param formData the updated category fields bound from the submitted form
     * @return a redirect URL to the updated category view
     */
    @PostMapping("/categories")
    public String createContact(@ModelAttribute Category formData){
        log.info("Requête Post Create reçue sur /categories");
        Category addedCategory = categoryService.createCategory(formData);
        return "redirect:/category?id=" + addedCategory.getIdCategory();
    }

    /**
     * Displays a paginated list of contacts.
     *
     * @param model the model used to pass data to the view
     * @param page  the page number to display (defaults to 0)
     * @param size  the number of contacts per page (defaults to 10)
     * @return the name of the contacts view
     */
    @GetMapping("/contacts")
    public String contacts(Model model,
                           @RequestParam(name = "page", defaultValue = "0") int page,
                           @RequestParam(name = "size", defaultValue = "10") int size) {
        log.info("Requête GET ListContact reçue sur /contacts (page={}) (size={})", page, size);
        if (page < 0) {
            page = 0;
        }
        Page<Contact> contactsPage = contactService.getContactsByPage(page, size);
        model.addAttribute("contactsPage", contactsPage);

        return "contacts";
    }

    /**
     * Create a contact from submitted form data and redirects to its detail page.
     *
     * @param formData the updated contact fields bound from the submitted form
     * @return a redirect URL to the updated contact view
     */
    @PostMapping("/contacts")
    public String createContact(@ModelAttribute Contact formData){
        log.info("Requête Post Create reçue sur /contacts");
        Contact addedContact = contactService.createContact(formData);
        return "redirect:/contact?id=" + addedContact.getId();
    }

    /**
     * Deletes a contact and redirects to the contacts page.
     *
     * @param id                 the ID of the contact to delete
     * @param page               the page number to return to (defaults to 0)
     * @param keyword            the search keyword to preserve in the redirect (defaults to an empty string)
     * @param categoryId         the optional category ID
     * @param redirectAttributes attributes to include in the redirect URL
     * @return a redirect to the contacts page
     */
    @PostMapping("/delete")
    public String deleteContact(@RequestParam("id") Long id,
                                @RequestParam(name = "page", defaultValue = "0") int page,
                                @RequestParam(name = "keyword", defaultValue = "") String keyword,
                                @RequestParam(name = "categoryId", required = false) Long categoryId,
                                RedirectAttributes redirectAttributes) {

        log.info("Requête POST Delete reçue sur /delete (id={}) (page={})", id, page);

        contactService.deleteContactById(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

             /*
            if(categoryId!=null){ redirectAttributes.addAttribute("categoryId", categoryId);}
            */

        return "redirect:/contacts";
    }

    /**
     * Updates an existing contact from submitted form data and redirects to its detail page.
     *
     * @param id the identifier of the contact to update
     * @param formData the updated contact fields bound from the submitted form
     * @param categoryId the optional identifier of the selected category
     * @return a redirect URL to the updated contact view
     */
    @PostMapping("/contacts/{id}")
    public String updateContact(
            @PathVariable Long id,
            @ModelAttribute Contact formData,
            @RequestParam(required = false) Long categoryId) {

        log.info("Requête POST Update reçue sur /contacts (id={}, categoryId={})", id, categoryId);

        if (categoryId != null) {
            Category category = categoryService.getById(categoryId)
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: " + categoryId));
            formData.setCategory(category);
        } else {
            formData.setCategory(null);
        }

        contactService.updateContact(id, formData);
        return "redirect:/contact?id=" + id;
    }
}

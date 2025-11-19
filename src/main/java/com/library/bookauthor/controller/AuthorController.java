package com.library.bookauthor.controller;

import com.library.bookauthor.entity.Author;
import com.library.bookauthor.exception.DuplicateResourceException;
import com.library.bookauthor.exception.ResourceNotFoundException;
import com.library.bookauthor.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
@RequiredArgsConstructor
@Slf4j
public class AuthorController {
    
    private final AuthorService authorService;
    
    /**
     * Show all authors
     */
    @GetMapping
    public String listAuthors(Model model) {
        log.info("Displaying all authors");
        model.addAttribute("authors", authorService.getAllAuthors());
        return "author/list";
    }
    
    /**
     * Show form to create new author
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        log.info("Displaying create author form");
        model.addAttribute("author", new Author());
        return "author/form";
    }
    
    /**
     * Create a new author
     */
    @PostMapping
    public String createAuthor(@Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        log.info("Processing create author request");
        
        if (bindingResult.hasErrors()) {
            log.warn("Validation errors in author creation");
            return "author/form";
        }
        
        try {
            Author createdAuthor = authorService.createAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Author '" + createdAuthor.getName() + "' created successfully!");
            return "redirect:/authors";
        } catch (DuplicateResourceException e) {
            log.error("Duplicate author email: {}", author.getEmail());
            model.addAttribute("errorMessage", e.getMessage());
            return "author/form";
        } catch (Exception e) {
            log.error("Error creating author", e);
            model.addAttribute("errorMessage", "An error occurred while creating the author");
            return "author/form";
        }
    }
    
    /**
     * Show form to edit author
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        log.info("Displaying edit author form for ID: {}", id);
        
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            model.addAttribute("isEdit", true);
            return "author/form";
        } catch (ResourceNotFoundException e) {
            log.error("Author not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }
    
    /**
     * Update author
     */
    @PostMapping("/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        log.info("Processing update author request for ID: {}", id);
        
        if (bindingResult.hasErrors()) {
            log.warn("Validation errors in author update");
            model.addAttribute("isEdit", true);
            return "author/form";
        }
        
        try {
            Author updatedAuthor = authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Author '" + updatedAuthor.getName() + "' updated successfully!");
            return "redirect:/authors";
        } catch (ResourceNotFoundException e) {
            log.error("Author not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        } catch (DuplicateResourceException e) {
            log.error("Duplicate author email: {}", author.getEmail());
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("isEdit", true);
            return "author/form";
        } catch (Exception e) {
            log.error("Error updating author", e);
            model.addAttribute("errorMessage", "An error occurred while updating the author");
            model.addAttribute("isEdit", true);
            return "author/form";
        }
    }
    
    /**
     * Delete author
     */
    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        log.info("Processing delete author request for ID: {}", id);
        
        try {
            authorService.deleteAuthor(id);
            redirectAttributes.addFlashAttribute("successMessage", "Author deleted successfully!");
        } catch (ResourceNotFoundException e) {
            log.error("Author not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (Exception e) {
            log.error("Error deleting author", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Cannot delete author with associated books");
        }
        
        return "redirect:/authors";
    }
    
    /**
     * View author details
     */
    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        log.info("Displaying author details for ID: {}", id);
        
        try {
            Author author = authorService.getAuthorWithBooks(id);
            model.addAttribute("author", author);
            return "author/view";
        } catch (ResourceNotFoundException e) {
            log.error("Author not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }
}

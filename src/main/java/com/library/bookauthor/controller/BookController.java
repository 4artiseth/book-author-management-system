package com.library.bookauthor.controller;

import com.library.bookauthor.dto.BookAuthorDTO;
import com.library.bookauthor.entity.Book;
import com.library.bookauthor.exception.DuplicateResourceException;
import com.library.bookauthor.exception.ResourceNotFoundException;
import com.library.bookauthor.service.AuthorService;
import com.library.bookauthor.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
@Slf4j
public class BookController {
    
    private final BookService bookService;
    private final AuthorService authorService;
    
    /**
     * Show all books
     */
    @GetMapping
    public String listBooks(Model model) {
        log.info("Displaying all books");
        model.addAttribute("books", bookService.getAllBooks());
        return "book/list";
    }
    
    /**
     * Show all books with authors using INNER JOIN
     */
    @GetMapping("/with-authors")
    public String listBooksWithAuthors(Model model) {
        log.info("Displaying all books with authors using INNER JOIN");
        List<BookAuthorDTO> booksWithAuthors = bookService.getAllBooksWithAuthors();
        model.addAttribute("booksWithAuthors", booksWithAuthors);
        return "book/list-with-authors";
    }
    
    /**
     * Show form to create new book
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        log.info("Displaying create book form");
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        return "book/form";
    }
    
    /**
     * Create a new book
     */
    @PostMapping
    public String createBook(@Valid @ModelAttribute("book") Book book,
                            BindingResult bindingResult,
                            @RequestParam("authorId") Long authorId,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        log.info("Processing create book request");
        
        if (bindingResult.hasErrors()) {
            log.warn("Validation errors in book creation");
            model.addAttribute("authors", authorService.getAllAuthors());
            return "book/form";
        }
        
        try {
            Book createdBook = bookService.createBook(book, authorId);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Book '" + createdBook.getTitle() + "' created successfully!");
            return "redirect:/books";
        } catch (ResourceNotFoundException e) {
            log.error("Author not found with ID: {}", authorId);
            model.addAttribute("errorMessage", "Selected author not found");
            model.addAttribute("authors", authorService.getAllAuthors());
            return "book/form";
        } catch (DuplicateResourceException e) {
            log.error("Duplicate book ISBN: {}", book.getIsbn());
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            return "book/form";
        } catch (Exception e) {
            log.error("Error creating book", e);
            model.addAttribute("errorMessage", "An error occurred while creating the book");
            model.addAttribute("authors", authorService.getAllAuthors());
            return "book/form";
        }
    }
    
    /**
     * Show form to edit book
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        log.info("Displaying edit book form for ID: {}", id);
        
        try {
            Book book = bookService.getBookWithAuthor(id);
            model.addAttribute("book", book);
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("isEdit", true);
            return "book/form";
        } catch (ResourceNotFoundException e) {
            log.error("Book not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }
    
    /**
     * Update book
     */
    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id,
                            @Valid @ModelAttribute("book") Book book,
                            BindingResult bindingResult,
                            @RequestParam("authorId") Long authorId,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        log.info("Processing update book request for ID: {}", id);
        
        if (bindingResult.hasErrors()) {
            log.warn("Validation errors in book update");
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("isEdit", true);
            return "book/form";
        }
        
        try {
            Book updatedBook = bookService.updateBook(id, book, authorId);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Book '" + updatedBook.getTitle() + "' updated successfully!");
            return "redirect:/books";
        } catch (ResourceNotFoundException e) {
            log.error("Book or Author not found");
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        } catch (DuplicateResourceException e) {
            log.error("Duplicate book ISBN: {}", book.getIsbn());
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("isEdit", true);
            return "book/form";
        } catch (Exception e) {
            log.error("Error updating book", e);
            model.addAttribute("errorMessage", "An error occurred while updating the book");
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("isEdit", true);
            return "book/form";
        }
    }
    
    /**
     * Delete book
     */
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        log.info("Processing delete book request for ID: {}", id);
        
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully!");
        } catch (ResourceNotFoundException e) {
            log.error("Book not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (Exception e) {
            log.error("Error deleting book", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "An error occurred while deleting the book");
        }
        
        return "redirect:/books";
    }
    
    /**
     * View book details
     */
    @GetMapping("/{id}")
    public String viewBook(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        log.info("Displaying book details for ID: {}", id);
        
        try {
            Book book = bookService.getBookWithAuthor(id);
            model.addAttribute("book", book);
            return "book/view";
        } catch (ResourceNotFoundException e) {
            log.error("Book not found with ID: {}", id);
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }
}

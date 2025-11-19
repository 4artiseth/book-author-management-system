package com.library.bookauthor.service;

import com.library.bookauthor.dto.BookAuthorDTO;
import com.library.bookauthor.entity.Author;
import com.library.bookauthor.entity.Book;
import com.library.bookauthor.exception.DuplicateResourceException;
import com.library.bookauthor.exception.ResourceNotFoundException;
import com.library.bookauthor.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BookService {
    
    private final BookRepository bookRepository;
    private final AuthorService authorService;
    
    /**
     * Create a new book
     */
    public Book createBook(Book book, Long authorId) {
        log.info("Creating new book: {}", book.getTitle());
        
        // Check if ISBN already exists
        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new DuplicateResourceException("Book", "ISBN", book.getIsbn());
        }
        
        // Get author
        Author author = authorService.getAuthorById(authorId);
        book.setAuthor(author);
        
        try {
            Book savedBook = bookRepository.save(book);
            log.info("Book created successfully with ID: {}", savedBook.getId());
            return savedBook;
        } catch (DataIntegrityViolationException e) {
            log.error("Data integrity violation while creating book", e);
            throw new DuplicateResourceException("Book with this ISBN already exists");
        }
    }
    
    /**
     * Get all books
     */
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        log.info("Fetching all books");
        return bookRepository.findAll();
    }
    
    /**
     * Get book by ID
     */
    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        log.info("Fetching book with ID: {}", id);
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", id));
    }
    
    /**
     * Get book with author
     */
    @Transactional(readOnly = true)
    public Book getBookWithAuthor(Long id) {
        log.info("Fetching book with author for ID: {}", id);
        return bookRepository.findByIdWithAuthor(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", id));
    }
    
    /**
     * Update book
     */
    public Book updateBook(Long id, Book bookDetails, Long authorId) {
        log.info("Updating book with ID: {}", id);
        
        Book book = getBookById(id);
        
        // Check if new ISBN is already taken by another book
        if (!book.getIsbn().equals(bookDetails.getIsbn()) &&
                bookRepository.existsByIsbnAndIdNot(bookDetails.getIsbn(), id)) {
            throw new DuplicateResourceException("Book", "ISBN", bookDetails.getIsbn());
        }
        
        // Get author
        Author author = authorService.getAuthorById(authorId);
        
        book.setTitle(bookDetails.getTitle());
        book.setIsbn(bookDetails.getIsbn());
        book.setPublicationYear(bookDetails.getPublicationYear());
        book.setPrice(bookDetails.getPrice());
        book.setGenre(bookDetails.getGenre());
        book.setAuthor(author);
        
        try {
            Book updatedBook = bookRepository.save(book);
            log.info("Book updated successfully with ID: {}", updatedBook.getId());
            return updatedBook;
        } catch (DataIntegrityViolationException e) {
            log.error("Data integrity violation while updating book", e);
            throw new DuplicateResourceException("Book with this ISBN already exists");
        }
    }
    
    /**
     * Delete book
     */
    public void deleteBook(Long id) {
        log.info("Deleting book with ID: {}", id);
        Book book = getBookById(id);
        bookRepository.delete(book);
        log.info("Book deleted successfully with ID: {}", id);
    }
    
    /**
     * Get all books with authors using INNER JOIN
     */
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getAllBooksWithAuthors() {
        log.info("Fetching all books with authors using INNER JOIN");
        return bookRepository.findAllBooksWithAuthors();
    }
    
    /**
     * Get books by author nationality
     */
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getBooksByAuthorNationality(String nationality) {
        log.info("Fetching books by author nationality: {}", nationality);
        return bookRepository.findBooksByAuthorNationality(nationality);
    }
    
    /**
     * Get books by genre with authors
     */
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getBooksByGenreWithAuthors(String genre) {
        log.info("Fetching books by genre with authors: {}", genre);
        return bookRepository.findBooksByGenreWithAuthors(genre);
    }
    
    /**
     * Get books by author
     */
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthor(Long authorId) {
        log.info("Fetching books by author ID: {}", authorId);
        return bookRepository.findByAuthorId(authorId);
    }
}

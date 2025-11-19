package com.library.bookauthor.service;

import com.library.bookauthor.entity.Author;
import com.library.bookauthor.exception.DuplicateResourceException;
import com.library.bookauthor.exception.ResourceNotFoundException;
import com.library.bookauthor.repository.AuthorRepository;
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
public class AuthorService {
    
    private final AuthorRepository authorRepository;
    
    /**
     * Create a new author
     */
    public Author createAuthor(Author author) {
        log.info("Creating new author: {}", author.getName());
        
        // Check if email already exists
        if (authorRepository.findByEmail(author.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Author", "email", author.getEmail());
        }
        
        try {
            Author savedAuthor = authorRepository.save(author);
            log.info("Author created successfully with ID: {}", savedAuthor.getId());
            return savedAuthor;
        } catch (DataIntegrityViolationException e) {
            log.error("Data integrity violation while creating author", e);
            throw new DuplicateResourceException("Author with this email already exists");
        }
    }
    
    /**
     * Get all authors
     */
    @Transactional(readOnly = true)
    public List<Author> getAllAuthors() {
        log.info("Fetching all authors");
        return authorRepository.findAll();
    }
    
    /**
     * Get author by ID
     */
    @Transactional(readOnly = true)
    public Author getAuthorById(Long id) {
        log.info("Fetching author with ID: {}", id);
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author", "id", id));
    }
    
    /**
     * Get author with books
     */
    @Transactional(readOnly = true)
    public Author getAuthorWithBooks(Long id) {
        log.info("Fetching author with books for ID: {}", id);
        return authorRepository.findByIdWithBooks(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author", "id", id));
    }
    
    /**
     * Update author
     */
    public Author updateAuthor(Long id, Author authorDetails) {
        log.info("Updating author with ID: {}", id);
        
        Author author = getAuthorById(id);
        
        // Check if new email is already taken by another author
        if (!author.getEmail().equals(authorDetails.getEmail()) &&
                authorRepository.existsByEmailAndIdNot(authorDetails.getEmail(), id)) {
            throw new DuplicateResourceException("Author", "email", authorDetails.getEmail());
        }
        
        author.setName(authorDetails.getName());
        author.setEmail(authorDetails.getEmail());
        author.setBio(authorDetails.getBio());
        author.setNationality(authorDetails.getNationality());
        
        try {
            Author updatedAuthor = authorRepository.save(author);
            log.info("Author updated successfully with ID: {}", updatedAuthor.getId());
            return updatedAuthor;
        } catch (DataIntegrityViolationException e) {
            log.error("Data integrity violation while updating author", e);
            throw new DuplicateResourceException("Author with this email already exists");
        }
    }
    
    /**
     * Delete author
     */
    public void deleteAuthor(Long id) {
        log.info("Deleting author with ID: {}", id);
        Author author = getAuthorById(id);
        authorRepository.delete(author);
        log.info("Author deleted successfully with ID: {}", id);
    }
    
    /**
     * Get authors by nationality
     */
    @Transactional(readOnly = true)
    public List<Author> getAuthorsByNationality(String nationality) {
        log.info("Fetching authors by nationality: {}", nationality);
        return authorRepository.findByNationality(nationality);
    }
}

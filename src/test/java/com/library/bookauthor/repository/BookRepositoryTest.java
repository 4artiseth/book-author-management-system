package com.library.bookauthor.repository;

import com.library.bookauthor.dto.BookAuthorDTO;
import com.library.bookauthor.entity.Author;
import com.library.bookauthor.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.test.context.TestPropertySource;

@DataJpaTest
@TestPropertySource(properties = "spring.sql.init.mode=never")
class BookRepositoryTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired
    private BookRepository bookRepository;
    
    private Author testAuthor;
    private Book testBook;
    
    @BeforeEach
    void setUp() {
        testAuthor = new Author();
        testAuthor.setName("Test Author");
        testAuthor.setEmail("test@example.com");
        testAuthor.setBio("Test bio");
        testAuthor.setNationality("American");
        testAuthor = entityManager.persist(testAuthor);
        
        testBook = new Book();
        testBook.setTitle("Test Book");
        testBook.setIsbn("978-0-123456-78-9");
        testBook.setPublicationYear(2024);
        testBook.setPrice(299.99);
        testBook.setGenre("Fiction");
        testBook.setAuthor(testAuthor);
    }
    
    @Test
    void testSaveBook() {
        // When
        Book savedBook = bookRepository.save(testBook);
        
        // Then
        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("Test Book");
    }
    
    @Test
    void testFindByIsbn() {
        // Given
        entityManager.persist(testBook);
        entityManager.flush();
        
        // When
        Optional<Book> found = bookRepository.findByIsbn("978-0-123456-78-9");
        
        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Book");
    }
    
    @Test
    void testFindByGenre() {
        // Given
        entityManager.persist(testBook);
        
        Book anotherBook = new Book();
        anotherBook.setTitle("Another Fiction Book");
        anotherBook.setIsbn("978-0-987654-32-1");
        anotherBook.setPublicationYear(2023);
        anotherBook.setPrice(199.99);
        anotherBook.setGenre("Fiction");
        anotherBook.setAuthor(testAuthor);
        entityManager.persist(anotherBook);
        
        entityManager.flush();
        
        // When
        List<Book> books = bookRepository.findByGenre("Fiction");
        
        // Then
        assertThat(books).hasSize(2);
        assertThat(books).extracting(Book::getGenre)
                        .containsOnly("Fiction");
    }
    
    @Test
    void testFindByAuthorId() {
        // Given
        entityManager.persist(testBook);
        entityManager.flush();
        
        // When
        List<Book> books = bookRepository.findByAuthorId(testAuthor.getId());
        
        // Then
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Test Book");
    }
    
    @Test
    void testFindAllBooksWithAuthors() {
        // Given
        entityManager.persist(testBook);
        entityManager.flush();
        
        // When
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthors();
        
        // Then
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getBookTitle()).isEqualTo("Test Book");
        assertThat(results.get(0).getAuthorName()).isEqualTo("Test Author");
    }
    
    @Test
    void testFindBooksByAuthorNationality() {
        // Given
        entityManager.persist(testBook);
        entityManager.flush();
        
        // When
        List<BookAuthorDTO> results = bookRepository.findBooksByAuthorNationality("American");
        
        // Then
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getAuthorNationality()).isEqualTo("American");
    }
    
    @Test
    void testFindBooksByGenreWithAuthors() {
        // Given
        entityManager.persist(testBook);
        entityManager.flush();
        
        // When
        List<BookAuthorDTO> results = bookRepository.findBooksByGenreWithAuthors("Fiction");
        
        // Then
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getGenre()).isEqualTo("Fiction");
        assertThat(results.get(0).getAuthorName()).isEqualTo("Test Author");
    }
    
    @Test
    void testExistsByIsbnAndIdNot() {
        // Given
        Book savedBook = entityManager.persist(testBook);
        entityManager.flush();
        
        // When
        boolean exists = bookRepository.existsByIsbnAndIdNot("978-0-123456-78-9", savedBook.getId());
        boolean notExists = bookRepository.existsByIsbnAndIdNot("978-0-123456-78-9", 999L);
        
        // Then
        assertThat(exists).isFalse(); // Same book, should return false
        assertThat(notExists).isTrue(); // Different ID, should return true
    }
    
    @Test
    void testFindByIdWithAuthor() {
        // Given
        Book savedBook = entityManager.persist(testBook);
        entityManager.flush();
        entityManager.clear();
        
        // When
        Optional<Book> found = bookRepository.findByIdWithAuthor(savedBook.getId());
        
        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Book");
        assertThat(found.get().getAuthor().getName()).isEqualTo("Test Author");
    }
}

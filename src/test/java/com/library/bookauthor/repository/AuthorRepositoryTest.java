package com.library.bookauthor.repository;

import com.library.bookauthor.entity.Author;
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
class AuthorRepositoryTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired
    private AuthorRepository authorRepository;
    
    private Author testAuthor;
    
    @BeforeEach
    void setUp() {
        testAuthor = new Author();
        testAuthor.setName("Test Author");
        testAuthor.setEmail("test@example.com");
        testAuthor.setBio("Test bio");
        testAuthor.setNationality("American");
    }
    
    @Test
    void testSaveAuthor() {
        // When
        Author savedAuthor = authorRepository.save(testAuthor);
        
        // Then
        assertThat(savedAuthor).isNotNull();
        assertThat(savedAuthor.getId()).isNotNull();
        assertThat(savedAuthor.getName()).isEqualTo("Test Author");
    }
    
    @Test
    void testFindByEmail() {
        // Given
        entityManager.persist(testAuthor);
        entityManager.flush();
        
        // When
        Optional<Author> found = authorRepository.findByEmail("test@example.com");
        
        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Test Author");
    }
    
    @Test
    void testFindByNationality() {
        // Given
        entityManager.persist(testAuthor);
        
        Author anotherAuthor = new Author();
        anotherAuthor.setName("Another Author");
        anotherAuthor.setEmail("another@example.com");
        anotherAuthor.setBio("Another bio");
        anotherAuthor.setNationality("American");
        entityManager.persist(anotherAuthor);
        
        entityManager.flush();
        
        // When
        List<Author> authors = authorRepository.findByNationality("American");
        
        // Then
        assertThat(authors).hasSize(2);
        assertThat(authors).extracting(Author::getNationality)
                          .containsOnly("American");
    }
    
    @Test
    void testExistsByEmailAndIdNot() {
        // Given
        Author savedAuthor = entityManager.persist(testAuthor);
        entityManager.flush();
        
        // When
        boolean exists = authorRepository.existsByEmailAndIdNot("test@example.com", savedAuthor.getId());
        boolean notExists = authorRepository.existsByEmailAndIdNot("test@example.com", 999L);
        
        // Then
        assertThat(exists).isFalse(); // Same author, should return false
        assertThat(notExists).isTrue(); // Different ID, should return true
    }
    
    @Test
    void testFindAll() {
        // Given
        entityManager.persist(testAuthor);
        
        Author anotherAuthor = new Author();
        anotherAuthor.setName("Another Author");
        anotherAuthor.setEmail("another@example.com");
        anotherAuthor.setBio("Another bio");
        anotherAuthor.setNationality("British");
        entityManager.persist(anotherAuthor);
        
        entityManager.flush();
        
        // When
        List<Author> authors = authorRepository.findAll();
        
        // Then
        assertThat(authors).hasSize(2);
    }
    
    @Test
    void testDeleteAuthor() {
        // Given
        Author savedAuthor = entityManager.persist(testAuthor);
        entityManager.flush();
        
        // When
        authorRepository.deleteById(savedAuthor.getId());
        
        // Then
        Optional<Author> deleted = authorRepository.findById(savedAuthor.getId());
        assertThat(deleted).isEmpty();
    }
}

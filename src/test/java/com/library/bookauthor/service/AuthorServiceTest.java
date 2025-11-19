package com.library.bookauthor.service;

import com.library.bookauthor.entity.Author;
import com.library.bookauthor.exception.DuplicateResourceException;
import com.library.bookauthor.exception.ResourceNotFoundException;
import com.library.bookauthor.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {
    
    @Mock
    private AuthorRepository authorRepository;
    
    @InjectMocks
    private AuthorService authorService;
    
    private Author testAuthor;
    
    @BeforeEach
    void setUp() {
        testAuthor = new Author();
        testAuthor.setId(1L);
        testAuthor.setName("Test Author");
        testAuthor.setEmail("test@example.com");
        testAuthor.setBio("Test bio");
        testAuthor.setNationality("American");
    }
    
    @Test
    void testCreateAuthor_Success() {
        // Given
        when(authorRepository.findByEmail(testAuthor.getEmail())).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenReturn(testAuthor);
        
        // When
        Author created = authorService.createAuthor(testAuthor);
        
        // Then
        assertThat(created).isNotNull();
        assertThat(created.getName()).isEqualTo("Test Author");
        verify(authorRepository, times(1)).save(any(Author.class));
    }
    
    @Test
    void testCreateAuthor_DuplicateEmail() {
        // Given
        when(authorRepository.findByEmail(testAuthor.getEmail())).thenReturn(Optional.of(testAuthor));
        
        // When/Then
        assertThatThrownBy(() -> authorService.createAuthor(testAuthor))
            .isInstanceOf(DuplicateResourceException.class)
            .hasMessageContaining("email");
        
        verify(authorRepository, never()).save(any(Author.class));
    }
    
    @Test
    void testGetAllAuthors() {
        // Given
        List<Author> authors = Arrays.asList(testAuthor, new Author());
        when(authorRepository.findAll()).thenReturn(authors);
        
        // When
        List<Author> result = authorService.getAllAuthors();
        
        // Then
        assertThat(result).hasSize(2);
        verify(authorRepository, times(1)).findAll();
    }
    
    @Test
    void testGetAuthorById_Success() {
        // Given
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        
        // When
        Author found = authorService.getAuthorById(1L);
        
        // Then
        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Test Author");
        verify(authorRepository, times(1)).findById(1L);
    }
    
    @Test
    void testGetAuthorById_NotFound() {
        // Given
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());
        
        // When/Then
        assertThatThrownBy(() -> authorService.getAuthorById(999L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Author");
    }
    
    @Test
    void testUpdateAuthor_Success() {
        // Given
        Author updatedDetails = new Author();
        updatedDetails.setName("Updated Name");
        updatedDetails.setEmail("test@example.com"); // Same email
        updatedDetails.setBio("Updated bio");
        updatedDetails.setNationality("British");
        
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(authorRepository.existsByEmailAndIdNot(any(), any())).thenReturn(false);
        when(authorRepository.save(any(Author.class))).thenReturn(testAuthor);
        
        // When
        Author updated = authorService.updateAuthor(1L, updatedDetails);
        
        // Then
        assertThat(updated).isNotNull();
        verify(authorRepository, times(1)).save(any(Author.class));
    }
    
    @Test
    void testUpdateAuthor_DuplicateEmail() {
        // Given
        Author updatedDetails = new Author();
        updatedDetails.setName("Updated Name");
        updatedDetails.setEmail("newemail@example.com");
        updatedDetails.setBio("Updated bio");
        updatedDetails.setNationality("British");
        
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(authorRepository.existsByEmailAndIdNot("newemail@example.com", 1L)).thenReturn(true);
        
        // When/Then
        assertThatThrownBy(() -> authorService.updateAuthor(1L, updatedDetails))
            .isInstanceOf(DuplicateResourceException.class);
        
        verify(authorRepository, never()).save(any(Author.class));
    }
    
    @Test
    void testDeleteAuthor_Success() {
        // Given
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        doNothing().when(authorRepository).delete(any(Author.class));
        
        // When
        authorService.deleteAuthor(1L);
        
        // Then
        verify(authorRepository, times(1)).delete(testAuthor);
    }
    
    @Test
    void testDeleteAuthor_NotFound() {
        // Given
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());
        
        // When/Then
        assertThatThrownBy(() -> authorService.deleteAuthor(999L))
            .isInstanceOf(ResourceNotFoundException.class);
        
        verify(authorRepository, never()).delete(any(Author.class));
    }
    
    @Test
    void testGetAuthorsByNationality() {
        // Given
        List<Author> americanAuthors = Arrays.asList(testAuthor);
        when(authorRepository.findByNationality("American")).thenReturn(americanAuthors);
        
        // When
        List<Author> result = authorService.getAuthorsByNationality("American");
        
        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNationality()).isEqualTo("American");
        verify(authorRepository, times(1)).findByNationality("American");
    }
}

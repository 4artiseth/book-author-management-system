package com.library.bookauthor.service;

import com.library.bookauthor.dto.BookAuthorDTO;
import com.library.bookauthor.entity.Author;
import com.library.bookauthor.entity.Book;
import com.library.bookauthor.exception.DuplicateResourceException;
import com.library.bookauthor.exception.ResourceNotFoundException;
import com.library.bookauthor.repository.BookRepository;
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
class BookServiceTest {
    
    @Mock
    private BookRepository bookRepository;
    
    @Mock
    private AuthorService authorService;
    
    @InjectMocks
    private BookService bookService;
    
    private Book testBook;
    private Author testAuthor;
    
    @BeforeEach
    void setUp() {
        testAuthor = new Author();
        testAuthor.setId(1L);
        testAuthor.setName("Test Author");
        testAuthor.setEmail("test@example.com");
        testAuthor.setNationality("American");
        
        testBook = new Book();
        testBook.setId(1L);
        testBook.setTitle("Test Book");
        testBook.setIsbn("978-0-123456-78-9");
        testBook.setPublicationYear(2024);
        testBook.setPrice(299.99);
        testBook.setGenre("Fiction");
        testBook.setAuthor(testAuthor);
    }
    
    @Test
    void testCreateBook_Success() {
        // Given
        when(bookRepository.findByIsbn(testBook.getIsbn())).thenReturn(Optional.empty());
        when(authorService.getAuthorById(1L)).thenReturn(testAuthor);
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);
        
        // When
        Book created = bookService.createBook(testBook, 1L);
        
        // Then
        assertThat(created).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Test Book");
        verify(bookRepository, times(1)).save(any(Book.class));
    }
    
    @Test
    void testCreateBook_DuplicateISBN() {
        // Given
        when(bookRepository.findByIsbn(testBook.getIsbn())).thenReturn(Optional.of(testBook));
        
        // When/Then
        assertThatThrownBy(() -> bookService.createBook(testBook, 1L))
            .isInstanceOf(DuplicateResourceException.class)
            .hasMessageContaining("ISBN");
        
        verify(bookRepository, never()).save(any(Book.class));
    }
    
    @Test
    void testGetAllBooks() {
        // Given
        List<Book> books = Arrays.asList(testBook, new Book());
        when(bookRepository.findAll()).thenReturn(books);
        
        // When
        List<Book> result = bookService.getAllBooks();
        
        // Then
        assertThat(result).hasSize(2);
        verify(bookRepository, times(1)).findAll();
    }
    
    @Test
    void testGetBookById_Success() {
        // Given
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        
        // When
        Book found = bookService.getBookById(1L);
        
        // Then
        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("Test Book");
        verify(bookRepository, times(1)).findById(1L);
    }
    
    @Test
    void testGetBookById_NotFound() {
        // Given
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());
        
        // When/Then
        assertThatThrownBy(() -> bookService.getBookById(999L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Book");
    }
    
    @Test
    void testUpdateBook_Success() {
        // Given
        Book updatedDetails = new Book();
        updatedDetails.setTitle("Updated Title");
        updatedDetails.setIsbn("978-0-123456-78-9"); // Same ISBN
        updatedDetails.setPublicationYear(2023);
        updatedDetails.setPrice(399.99);
        updatedDetails.setGenre("Thriller");
        
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookRepository.existsByIsbnAndIdNot(any(), any())).thenReturn(false);
        when(authorService.getAuthorById(1L)).thenReturn(testAuthor);
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);
        
        // When
        Book updated = bookService.updateBook(1L, updatedDetails, 1L);
        
        // Then
        assertThat(updated).isNotNull();
        verify(bookRepository, times(1)).save(any(Book.class));
    }
    
    @Test
    void testUpdateBook_DuplicateISBN() {
        // Given
        Book updatedDetails = new Book();
        updatedDetails.setTitle("Updated Title");
        updatedDetails.setIsbn("978-0-987654-32-1"); // Different ISBN
        updatedDetails.setPublicationYear(2023);
        updatedDetails.setPrice(399.99);
        updatedDetails.setGenre("Thriller");
        
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookRepository.existsByIsbnAndIdNot("978-0-987654-32-1", 1L)).thenReturn(true);
        
        // When/Then
        assertThatThrownBy(() -> bookService.updateBook(1L, updatedDetails, 1L))
            .isInstanceOf(DuplicateResourceException.class);
        
        verify(bookRepository, never()).save(any(Book.class));
    }
    
    @Test
    void testDeleteBook_Success() {
        // Given
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        doNothing().when(bookRepository).delete(any(Book.class));
        
        // When
        bookService.deleteBook(1L);
        
        // Then
        verify(bookRepository, times(1)).delete(testBook);
    }
    
    @Test
    void testGetAllBooksWithAuthors() {
        // Given
        BookAuthorDTO dto = new BookAuthorDTO(1L, "Test Book", "978-0-123456-78-9", 
                                              2024, 299.99, "Fiction", 
                                              1L, "Test Author", "test@example.com", "American");
        List<BookAuthorDTO> dtos = Arrays.asList(dto);
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(dtos);
        
        // When
        List<BookAuthorDTO> result = bookService.getAllBooksWithAuthors();
        
        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBookTitle()).isEqualTo("Test Book");
        assertThat(result.get(0).getAuthorName()).isEqualTo("Test Author");
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }
    
    @Test
    void testGetBooksByAuthorNationality() {
        // Given
        BookAuthorDTO dto = new BookAuthorDTO(1L, "Test Book", "978-0-123456-78-9", 
                                              2024, 299.99, "Fiction", 
                                              1L, "Test Author", "test@example.com", "American");
        List<BookAuthorDTO> dtos = Arrays.asList(dto);
        when(bookRepository.findBooksByAuthorNationality("American")).thenReturn(dtos);
        
        // When
        List<BookAuthorDTO> result = bookService.getBooksByAuthorNationality("American");
        
        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorNationality()).isEqualTo("American");
        verify(bookRepository, times(1)).findBooksByAuthorNationality("American");
    }
    
    @Test
    void testGetBooksByGenreWithAuthors() {
        // Given
        BookAuthorDTO dto = new BookAuthorDTO(1L, "Test Book", "978-0-123456-78-9", 
                                              2024, 299.99, "Fiction", 
                                              1L, "Test Author", "test@example.com", "American");
        List<BookAuthorDTO> dtos = Arrays.asList(dto);
        when(bookRepository.findBooksByGenreWithAuthors("Fiction")).thenReturn(dtos);
        
        // When
        List<BookAuthorDTO> result = bookService.getBooksByGenreWithAuthors("Fiction");
        
        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getGenre()).isEqualTo("Fiction");
        verify(bookRepository, times(1)).findBooksByGenreWithAuthors("Fiction");
    }
    
    @Test
    void testGetBooksByAuthor() {
        // Given
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findByAuthorId(1L)).thenReturn(books);
        
        // When
        List<Book> result = bookService.getBooksByAuthor(1L);
        
        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test Book");
        verify(bookRepository, times(1)).findByAuthorId(1L);
    }
}

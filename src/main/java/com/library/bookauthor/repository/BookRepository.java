package com.library.bookauthor.repository;

import com.library.bookauthor.dto.BookAuthorDTO;
import com.library.bookauthor.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    /**
     * Find books by genre
     */
    List<Book> findByGenre(String genre);
    
    /**
     * Find books by author
     */
    List<Book> findByAuthorId(Long authorId);
    
    /**
     * Find book by ISBN
     */
    Optional<Book> findByIsbn(String isbn);
    
    /**
     * Custom INNER JOIN query to get books with their authors
     * This query performs an inner join between Book and Author entities
     * and returns a DTO with combined information
     */
    @Query("SELECT new com.library.bookauthor.dto.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.publicationYear, b.price, b.genre, " +
           "a.id, a.name, a.email, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthors();
    
    /**
     * Custom INNER JOIN query to find books by author nationality
     */
    @Query("SELECT new com.library.bookauthor.dto.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.publicationYear, b.price, b.genre, " +
           "a.id, a.name, a.email, a.nationality) " +
           "FROM Book b INNER JOIN b.author a WHERE a.nationality = :nationality")
    List<BookAuthorDTO> findBooksByAuthorNationality(@Param("nationality") String nationality);
    
    /**
     * Custom INNER JOIN query to find books by genre with author details
     */
    @Query("SELECT new com.library.bookauthor.dto.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.publicationYear, b.price, b.genre, " +
           "a.id, a.name, a.email, a.nationality) " +
           "FROM Book b INNER JOIN b.author a WHERE b.genre = :genre")
    List<BookAuthorDTO> findBooksByGenreWithAuthors(@Param("genre") String genre);
    
    /**
     * Check if ISBN already exists for update operation
     */
    @Query("SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END FROM Book b WHERE b.isbn = :isbn AND b.id <> :id")
    boolean existsByIsbnAndIdNot(String isbn, Long id);
    
    /**
     * Find book with author details
     */
    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.id = :id")
    Optional<Book> findByIdWithAuthor(Long id);
}

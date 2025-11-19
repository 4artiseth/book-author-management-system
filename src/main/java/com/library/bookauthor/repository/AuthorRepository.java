package com.library.bookauthor.repository;

import com.library.bookauthor.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    
    /**
     * Find author by email
     */
    Optional<Author> findByEmail(String email);
    
    /**
     * Find authors by nationality
     */
    List<Author> findByNationality(String nationality);
    
    /**
     * Custom query to find authors with their book count
     */
    @Query("SELECT a FROM Author a LEFT JOIN FETCH a.books WHERE a.id = :id")
    Optional<Author> findByIdWithBooks(Long id);
    
    /**
     * Check if email already exists for update operation
     */
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Author a WHERE a.email = :email AND a.id <> :id")
    boolean existsByEmailAndIdNot(String email, Long id);
}

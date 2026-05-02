package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Find authors by nationality
    List<Author> findByNationality(String nationality);

    // Find authors whose name contains the given string (case-insensitive)
    List<Author> findByNameContainingIgnoreCase(String name);

    // Custom query: authors who have at least one book
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    // Custom query: count books per author
    @Query("SELECT a.name, COUNT(b) FROM Author a INNER JOIN a.books b GROUP BY a.id, a.name")
    List<Object[]> countBooksPerAuthor();
}

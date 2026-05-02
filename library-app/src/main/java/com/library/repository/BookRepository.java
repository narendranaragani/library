package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by genre
    List<Book> findByGenre(String genre);

    // Find books by author id
    List<Book> findByAuthorId(Long authorId);

    // Find book by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Custom INNER JOIN query returning DTO
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishedYear, b.isbn, b.price, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthors();

    // Custom query: books by genre with author info
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishedYear, b.isbn, b.price, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a WHERE b.genre = :genre")
    List<BookAuthorDTO> findBooksByGenreWithAuthor(@Param("genre") String genre);

    // Books published after a given year
    @Query("SELECT b FROM Book b WHERE b.publishedYear > :year")
    List<Book> findBooksPublishedAfter(@Param("year") int year);
}

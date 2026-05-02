package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
                new Author("George Orwell", "British", 1903, "Dystopian fiction writer."));
    }

    @Test
    void testSaveAndFindById() {
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    void testFindByNationality() {
        authorRepository.save(new Author("Jane Austen", "British", 1775, "Romance novelist."));
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(2);
    }

    @Test
    void testFindByNameContainingIgnoreCase() {
        authorRepository.save(new Author("Orwell Fan", "American", 1980, "Fan."));
        List<Author> result = authorRepository.findByNameContainingIgnoreCase("orwell");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    void testFindAuthorsWithBooks() {
        Book book = new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, savedAuthor);
        bookRepository.save(book);

        List<Author> authorsWithBooks = authorRepository.findAuthorsWithBooks();
        assertThat(authorsWithBooks).hasSize(1);
        assertThat(authorsWithBooks.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    void testUpdateAuthor() {
        savedAuthor.setNationality("English");
        authorRepository.save(savedAuthor);

        Optional<Author> updated = authorRepository.findById(savedAuthor.getId());
        assertThat(updated.get().getNationality()).isEqualTo("English");
    }

    @Test
    void testDeleteAuthor() {
        Long id = savedAuthor.getId();
        authorRepository.deleteById(id);
        assertThat(authorRepository.findById(id)).isEmpty();
    }

    @Test
    void testCountBooksPerAuthor() {
        bookRepository.save(new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, savedAuthor));
        bookRepository.save(new Book("Animal Farm", "Satire", 1945, "ISBN-002", 7.99, savedAuthor));

        List<Object[]> results = authorRepository.countBooksPerAuthor();
        assertThat(results).hasSize(1);
        assertThat(results.get(0)[0]).isEqualTo("George Orwell");
        assertThat(results.get(0)[1]).isEqualTo(2L);
    }
}

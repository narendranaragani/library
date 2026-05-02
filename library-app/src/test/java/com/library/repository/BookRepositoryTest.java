package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        author = authorRepository.save(
                new Author("George Orwell", "British", 1903, "Bio"));
    }

    @Test
    void testSaveAndFindBook() {
        Book book = bookRepository.save(
                new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author));
        Optional<Book> found = bookRepository.findById(book.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
    }

    @Test
    void testFindByGenre() {
        bookRepository.save(new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author));
        bookRepository.save(new Book("Animal Farm", "Satire", 1945, "ISBN-002", 7.99, author));
        List<Book> dystopian = bookRepository.findByGenre("Dystopian");
        assertThat(dystopian).hasSize(1);
        assertThat(dystopian.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    void testFindByIsbn() {
        bookRepository.save(new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author));
        Optional<Book> book = bookRepository.findByIsbn("ISBN-001");
        assertThat(book).isPresent();
    }

    @Test
    void testFindAllBooksWithAuthors_InnerJoin() {
        bookRepository.save(new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author));
        List<BookAuthorDTO> result = bookRepository.findAllBooksWithAuthors();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorName()).isEqualTo("George Orwell");
        assertThat(result.get(0).getBookTitle()).isEqualTo("1984");
    }

    @Test
    void testFindBooksPublishedAfter() {
        bookRepository.save(new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author));
        bookRepository.save(new Book("Old Book", "Classic", 1800, "ISBN-002", 5.99, author));
        List<Book> recent = bookRepository.findBooksPublishedAfter(1900);
        assertThat(recent).hasSize(1);
        assertThat(recent.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    void testUpdateBook() {
        Book book = bookRepository.save(
                new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author));
        book.setPrice(12.99);
        bookRepository.save(book);
        assertThat(bookRepository.findById(book.getId()).get().getPrice()).isEqualTo(12.99);
    }
}

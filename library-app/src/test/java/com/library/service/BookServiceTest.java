package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    private Author author;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", 1903, "Bio");
        author.setId(1L);

        book1 = new Book("1984", "Dystopian", 1949, "ISBN-001", 9.99, author);
        book1.setId(1L);

        book2 = new Book("Animal Farm", "Satire", 1945, "ISBN-002", 7.99, author);
        book2.setId(2L);
    }

    @Test
    void testGetAllBooks() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));
        List<Book> result = bookService.getAllBooks();
        assertThat(result).hasSize(2);
    }

    @Test
    void testGetBookById_Found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        Optional<Book> result = bookService.getBookById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("1984");
    }

    @Test
    void testGetBookById_NotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThat(bookService.getBookById(99L)).isEmpty();
    }

    @Test
    void testSaveBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(book1);
        Book saved = bookService.saveBook(book1);
        assertThat(saved.getTitle()).isEqualTo("1984");
        verify(bookRepository, times(1)).save(book1);
    }

    @Test
    void testUpdateBook_Success() {
        Book updated = new Book("1984 Updated", "Dystopian", 1950, "ISBN-001-U", 11.99, author);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        bookService.updateBook(1L, updated, 1L);
        verify(bookRepository, times(1)).save(any(Book.class));
        assertThat(book1.getTitle()).isEqualTo("1984 Updated");
    }

    @Test
    void testUpdateBook_BookNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class,
                () -> bookService.updateBook(99L, new Book(), 1L));
    }

    @Test
    void testDeleteBook() {
        doNothing().when(bookRepository).deleteById(1L);
        bookService.deleteBook(1L);
        verify(bookRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetAllBooksWithAuthors() {
        BookAuthorDTO dto = new BookAuthorDTO(1L, "1984", "Dystopian", 1949,
                "ISBN-001", 9.99, 1L, "George Orwell", "British");
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.getAllBooksWithAuthors();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBookTitle()).isEqualTo("1984");
    }

    @Test
    void testIsbnExists() {
        when(bookRepository.findByIsbn("ISBN-001")).thenReturn(Optional.of(book1));
        assertThat(bookService.isbnExists("ISBN-001")).isTrue();

        when(bookRepository.findByIsbn("NOTEXIST")).thenReturn(Optional.empty());
        assertThat(bookService.isbnExists("NOTEXIST")).isFalse();
    }
}

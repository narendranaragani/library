package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = new Author("George Orwell", "British", 1903, "Dystopian writer.");
        author1.setId(1L);
        author2 = new Author("J.K. Rowling", "British", 1965, "Fantasy writer.");
        author2.setId(2L);
    }

    @Test
    void testGetAllAuthors() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));
        List<Author> result = authorService.getAllAuthors();
        assertThat(result).hasSize(2);
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void testGetAuthorById_Found() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));
        Optional<Author> result = authorService.getAuthorById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    void testGetAuthorById_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Author> result = authorService.getAuthorById(99L);
        assertThat(result).isEmpty();
    }

    @Test
    void testSaveAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(author1);
        Author saved = authorService.saveAuthor(author1);
        assertThat(saved.getName()).isEqualTo("George Orwell");
        verify(authorRepository, times(1)).save(author1);
    }

    @Test
    void testUpdateAuthor_Success() {
        Author updatedData = new Author("George Orwell Updated", "English", 1903, "Updated bio.");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author result = authorService.updateAuthor(1L, updatedData);
        verify(authorRepository, times(1)).save(any(Author.class));
        assertThat(author1.getName()).isEqualTo("George Orwell Updated");
    }

    @Test
    void testUpdateAuthor_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        Author updatedData = new Author("X", "Y", 2000, "Z");
        assertThrows(RuntimeException.class, () -> authorService.updateAuthor(99L, updatedData));
    }

    @Test
    void testDeleteAuthor() {
        doNothing().when(authorRepository).deleteById(1L);
        authorService.deleteAuthor(1L);
        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetAuthorsWithBooks() {
        when(authorRepository.findAuthorsWithBooks()).thenReturn(List.of(author1));
        List<Author> result = authorService.getAuthorsWithBooks();
        assertThat(result).hasSize(1);
    }

    @Test
    void testExistsById() {
        when(authorRepository.existsById(1L)).thenReturn(true);
        assertThat(authorService.existsById(1L)).isTrue();
    }
}

package com.library.controller;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.service.AuthorService;
import com.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    // List all books (inner join result)
    @GetMapping
    public String listBooks(Model model) {
        List<BookAuthorDTO> books = bookService.getAllBooksWithAuthors();
        model.addAttribute("books", books);
        return "books/list";
    }

    // Show add book form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        return "books/form";
    }

    // Handle add book form submission
    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute("book") Book book,
                          BindingResult result,
                          @RequestParam("authorId") Long authorId,
                          RedirectAttributes redirectAttributes,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            return "books/form";
        }
        try {
            if (book.getIsbn() != null && !book.getIsbn().isEmpty() && bookService.isbnExists(book.getIsbn())) {
                model.addAttribute("errorMessage", "A book with this ISBN already exists.");
                model.addAttribute("authors", authorService.getAllAuthors());
                return "books/form";
            }
            authorService.getAuthorById(authorId).ifPresent(book::setAuthor);
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book added successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Data integrity violation: " + e.getMostSpecificCause().getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            return "books/form";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "An error occurred: " + e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            return "books/form";
        }
        return "redirect:/books";
    }

    // Show edit book form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return bookService.getBookById(id).map(book -> {
            model.addAttribute("book", book);
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("editMode", true);
            return "books/form";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found!");
            return "redirect:/books";
        });
    }

    // Handle edit book form submission
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             @RequestParam("authorId") Long authorId,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("editMode", true);
            return "books/form";
        }
        try {
            bookService.updateBook(id, book, authorId);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Data integrity violation: " + e.getMostSpecificCause().getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("editMode", true);
            return "books/form";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/books";
    }

    // View single book
    @GetMapping("/view/{id}")
    public String viewBook(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return bookService.getBookById(id).map(book -> {
            model.addAttribute("book", book);
            return "books/view";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found!");
            return "redirect:/books";
        });
    }

    // Delete book
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting book: " + e.getMessage());
        }
        return "redirect:/books";
    }
}

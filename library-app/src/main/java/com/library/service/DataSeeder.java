package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        if (authorRepository.count() > 0) return; // Prevent re-seeding

        // Seed 10 Authors
        Author a1 = authorRepository.save(new Author("George Orwell", "British", 1903, "Known for dystopian fiction and lucid prose."));
        Author a2 = authorRepository.save(new Author("J.K. Rowling", "British", 1965, "Author of the Harry Potter fantasy series."));
        Author a3 = authorRepository.save(new Author("Haruki Murakami", "Japanese", 1949, "Blends magical realism with everyday life."));
        Author a4 = authorRepository.save(new Author("Toni Morrison", "American", 1931, "Nobel Prize winner known for rich African-American narratives."));
        Author a5 = authorRepository.save(new Author("Gabriel García Márquez", "Colombian", 1927, "Pioneer of magical realism in Latin American literature."));
        Author a6 = authorRepository.save(new Author("Fyodor Dostoevsky", "Russian", 1821, "Explored psychology and philosophy in 19th-century Russia."));
        Author a7 = authorRepository.save(new Author("Jane Austen", "British", 1775, "Renowned for social commentary through romantic fiction."));
        Author a8 = authorRepository.save(new Author("Leo Tolstoy", "Russian", 1828, "Author of epic novels about Russian society."));
        Author a9 = authorRepository.save(new Author("Chimamanda Ngozi Adichie", "Nigerian", 1977, "Feminist author exploring identity and post-colonial Africa."));
        Author a10 = authorRepository.save(new Author("Mark Twain", "American", 1835, "Father of American literature with satirical wit."));

        // Seed 10 Books
        bookRepository.save(new Book("1984", "Dystopian", 1949, "ISBN-0001", 9.99, a1));
        bookRepository.save(new Book("Animal Farm", "Political Satire", 1945, "ISBN-0002", 7.99, a1));
        bookRepository.save(new Book("Harry Potter and the Sorcerer's Stone", "Fantasy", 1997, "ISBN-0003", 14.99, a2));
        bookRepository.save(new Book("Norwegian Wood", "Literary Fiction", 1987, "ISBN-0004", 11.99, a3));
        bookRepository.save(new Book("Beloved", "Historical Fiction", 1987, "ISBN-0005", 12.99, a4));
        bookRepository.save(new Book("One Hundred Years of Solitude", "Magical Realism", 1967, "ISBN-0006", 13.99, a5));
        bookRepository.save(new Book("Crime and Punishment", "Psychological Fiction", 1866, "ISBN-0007", 10.99, a6));
        bookRepository.save(new Book("Pride and Prejudice", "Romance", 1813, "ISBN-0008", 8.99, a7));
        bookRepository.save(new Book("War and Peace", "Historical Fiction", 1869, "ISBN-0009", 15.99, a8));
        bookRepository.save(new Book("Half of a Yellow Sun", "Historical Fiction", 2006, "ISBN-0010", 11.49, a9));

        System.out.println("✅ Database seeded with 10 authors and 10 books.");
    }
}

# Library Management System
A Spring Boot MVC application to manage Books and Authors.

## Entities
- **Author**: id, name, nationality, birthYear, bio (OneToMany → Books)
- **Book**: id, title, genre, publishedYear, isbn, price, author (ManyToOne → Author)

## Tech Stack
- Java 17, Spring Boot 3.2
- Spring MVC + JSP + JSTL
- Spring Data JPA + H2 (in-memory)
- JUnit 5 + Mockito

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Steps
```bash
git clone <your-repo-url>
cd library-app
mvn spring-boot:run
```

Open browser: http://localhost:8080

H2 Console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:librarydb`
- Username: `sa`, Password: (empty)

## Running Tests
```bash
mvn test
```

## Features
- ✅ 10 Authors + 10 Books seeded on startup
- ✅ Create/Read/Update/Delete for Authors and Books
- ✅ INNER JOIN query via JPQL (`BookRepository.findAllBooksWithAuthors`)
- ✅ Form validation with error messages
- ✅ ISBN uniqueness check
- ✅ Exception handling for data integrity violations
- ✅ JUnit + Mockito tests for repository and service layers

## Project Structure
```
src/
├── main/
│   ├── java/com/library/
│   │   ├── entity/          Author, Book, BookAuthorDTO
│   │   ├── repository/      AuthorRepository, BookRepository
│   │   ├── service/         AuthorService, BookService, DataSeeder
│   │   └── controller/      HomeController, AuthorController, BookController
│   └── webapp/
│       ├── WEB-INF/views/   JSP pages
│       └── css/             style.css
└── test/
    └── java/com/library/
        ├── repository/      AuthorRepositoryTest, BookRepositoryTest
        └── service/         AuthorServiceTest, BookServiceTest
```

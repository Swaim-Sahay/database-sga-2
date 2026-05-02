# Library Management (Spring Boot)

Small Spring Boot application demonstrating a simple library management system using Spring Data JPA, JSP views and an in-memory H2 database.

## Project overview

- Java 17, Spring Boot 3.x
- Packaging: WAR (can be run with embedded container or deployed to a servlet container)
- View technology: JSP (located under `src/main/webapp/WEB-INF/jsp`)
- In-memory DB: H2 (console enabled)

Primary features
- List books with their authors
- Create new books (select or create an author)
- Update existing books

## Quick start

Prerequisites

- Java 17 SDK
- Maven 3.6+

Build

```bash
cd library-app
mvn -U -DskipTests package
```

Run (standalone)

This project is packaged as a WAR but includes Spring Boot support. Run it with:

```bash
cd library-app
mvn spring-boot:run
```

Or run the packaged artifact:

```bash
java -jar target/library-0.0.1-SNAPSHOT.war
```

After the app starts, open http://localhost:8080/ (redirects to `/books`).

H2 console

The H2 console is available at http://localhost:8080/h2-console

JDBC URL (default): `jdbc:h2:mem:librarydb`
Username: `sa` (no password)

## Project structure

- `src/main/java` - application code
  - `controller` - MVC controllers (home + books)
  - `model` - JPA entities: `Book`, `Author`
  - `repository` - Spring Data repositories
  - `service` - service layer (`LibraryService`)
- `src/main/resources` - configuration (JPA + view prefix/suffix)
- `src/main/webapp/WEB-INF/jsp` - JSP view templates

## Endpoints

- `GET /` -> redirects to `/books`
- `GET /books` -> list all books
- `GET /books/new` -> show form to create a new book
- `POST /books` -> create a book
- `GET /books/edit/{id}` -> show update form for a book
- `POST /books/update/{id}` -> update a book

## Data model (short)

- Author { id, name, email, books }
- Book { id, title, genre, author }

Validation
- Fields `title`, `genre`, and `author` are required. Author email must be a valid email and unique.

## Tests

Run tests with:

```bash
cd library-app
mvn test
```



package com.example.library;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void testFindAllBooksWithAuthors() {
        Author author = new Author("Jane Doe", "jane@example.com");
        author = authorRepository.save(author);

        Book book = new Book("Spring Boot Guide", "Technology", author);
        bookRepository.save(book);

        List<Book> books = bookRepository.findAllBooksWithAuthors();
        
        assertNotNull(books);
        assertEquals(1, books.size());
        assertEquals("Jane Doe", books.get(0).getAuthor().getName());
    }
}

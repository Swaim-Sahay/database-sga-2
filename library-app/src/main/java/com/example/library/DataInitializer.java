package com.example.library;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (authorRepository.count() == 0) {
            // Populate 10 Authors
            for (int i = 1; i <= 10; i++) {
                authorRepository.save(new Author("Author " + i, "author" + i + "@example.com"));
            }

            // Populate 10 Books
            for (int i = 1; i <= 10; i++) {
                Author author = authorRepository.findById((long) ((i % 5) + 1)).orElseThrow();
                bookRepository.save(new Book("Book Title " + i, "Genre " + (i % 3 + 1), author));
            }
        }
    }
}

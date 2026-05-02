package com.example.library;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LibraryServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllBooksWithAuthors() {
        Author author = new Author("John Doe", "john@example.com");
        Book book1 = new Book("Title 1", "Genre 1", author);
        Book book2 = new Book("Title 2", "Genre 2", author);

        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book1, book2));

        List<Book> books = libraryService.getAllBooksWithAuthors();

        assertEquals(2, books.size());
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }

    @Test
    void testGetBookById() {
        Author author = new Author("John Doe", "john@example.com");
        Book book = new Book("Title 1", "Genre 1", author);
        book.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book found = libraryService.getBookById(1L);

        assertEquals("Title 1", found.getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testSaveBook() {
        Author author = new Author("John Doe", "john@example.com");
        Book book = new Book("Title 1", "Genre 1", author);

        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book saved = libraryService.saveBook(book);

        assertEquals("Title 1", saved.getTitle());
        verify(bookRepository, times(1)).save(book);
    }
}

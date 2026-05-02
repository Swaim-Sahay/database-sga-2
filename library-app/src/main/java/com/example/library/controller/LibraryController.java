package com.example.library.controller;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class LibraryController {

    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    // Read Operation
    @GetMapping
    public String listBooks(Model model) {
        // Fetching data from service layer using the custom query inner join
        List<Book> books = libraryService.getAllBooksWithAuthors();
        model.addAttribute("books", books);
        return "book-list";
    }

    // Create Operation - Form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "book-form";
    }

    // Create Operation - Submit
    @PostMapping
    public String saveBook(@ModelAttribute("book") Book book, RedirectAttributes redirectAttributes) {
        try {
            libraryService.saveBook(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book added successfully!");
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Database error: Could not save the book. " + e.getMessage());
            return "redirect:/books/new";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "An error occurred: " + e.getMessage());
            return "redirect:/books/new";
        }
    }

    // Update Operation - Form
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Book book = libraryService.getBookById(id);
        if (book == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found.");
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "book-update";
    }

    // Update Operation - Submit
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book bookDetails, RedirectAttributes redirectAttributes) {
        try {
            Book existingBook = libraryService.getBookById(id);
            if (existingBook != null) {
                existingBook.setTitle(bookDetails.getTitle());
                existingBook.setGenre(bookDetails.getGenre());
                existingBook.setAuthor(bookDetails.getAuthor());
                libraryService.saveBook(existingBook);
                redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
            }
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Database error: Could not update the book. " + e.getMessage());
            return "redirect:/books/edit/" + id;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "An error occurred: " + e.getMessage());
            return "redirect:/books/edit/" + id;
        }
    }
}

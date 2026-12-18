
package com.bn.bookservice.controller;

// Imports
import jakarta.annotation.PostConstruct;
import com.bn.bookservice.model.Book;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class BookController {

    // List to store multiple books
    private List<Book> books = new ArrayList<>();

    // Load sample books when the application starts
    @PostConstruct
    public void addSampleBooks() {

        Book book1 = new Book();

        book1.setBookId(101L);
        book1.setBookName("Atomic Habits");
        book1.setAuthor("James Clear");
        book1.setPrice(450.0);
        book1.setAvailableStock(25);

        books.add(book1);
    }

    // GET API to display all books
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return books;
    }
    // POST API to add a new book
@PostMapping("/books")
public Book addBook(@RequestBody Book book) {

    books.add(book);

    return book;
}
}

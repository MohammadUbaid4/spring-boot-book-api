
package com.example.bookapi.controller;

import com.example.bookapi.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private static List<Book> books = new ArrayList<>();

    // GET - Fetch all books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // POST - Add book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        books.add(book);
        return book;
    }

    // PUT - Update book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id,
                           @RequestBody Book updatedBook) {

        for (Book book : books) {
            if (book.getId() == id) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                return book;
            }
        }

        return null;
    }

    // DELETE - Delete book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        boolean removed = books.removeIf(
                book -> book.getId() == id
        );

        if (removed) {
            return "Book deleted successfully";
        }

        return "Book not found";
    }

}

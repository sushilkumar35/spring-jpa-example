package com.book.controller;

import com.book.entity.Book;
import com.book.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        if (savedBook != null) {
            return ResponseEntity.ok(savedBook);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //http://localhost:8080/book/v1/getBook/David

    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Optional<Book>> getBookByName(@PathVariable("bookName") String name) {
        Optional<Book> book = bookService.getBookByName(name);
        if (book.isPresent()) {
            return ResponseEntity.ok(book);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //http://localhost:8080/book/v1/by-author?author=David

    @GetMapping("/by-author")
    public ResponseEntity<Optional<Book>> getBookByAuthor(@RequestParam("author") String author) {
        Optional<Book> book = bookService.getBookByAuthor(author);
        if (book.isPresent()) {
            return ResponseEntity.ok(book);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //http://localhost:8080/book/v1/updateBook

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        Optional<Book> existingBook = bookService.getBookById(book.getId());
        if (existingBook.isPresent()) {
            Book updatedBook = bookService.updateBook(book);
            return ResponseEntity.ok(updatedBook);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //http://localhost:8080/book/v1/deleteBook/1

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<String> deleteBookById(@PathVariable("id") Integer id) {
        Optional<Book> existingBook = bookService.getBookById(id);
        if (existingBook.isPresent()) {
            bookService.deleteBookById(id);
            return ResponseEntity.ok("Records Deleted Successfully");
        } else {
            return ResponseEntity.ok("Records does not exist in DB");
        }
    }

}

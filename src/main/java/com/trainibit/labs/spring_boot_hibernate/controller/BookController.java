package com.trainibit.labs.spring_boot_hibernate.controller;

import com.trainibit.labs.spring_boot_hibernate.model.Book;
import com.trainibit.labs.spring_boot_hibernate.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

    @Autowired
    private BookService bookservice;


    @PostMapping("/saveBook")
    public ResponseEntity<Book> saveBook(@RequestBody Book book) {
        bookservice.saveBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/getBooks")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookservice.getAllBooks());
    }

    @GetMapping("/getBook/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookservice.getBookById(id));
    }

    @PutMapping("/updateBook/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        bookservice.updateBook(id, book);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id) {
        bookservice.deleteBook(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}

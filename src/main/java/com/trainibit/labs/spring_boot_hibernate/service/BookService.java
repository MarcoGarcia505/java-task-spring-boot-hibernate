package com.trainibit.labs.spring_boot_hibernate.service;

import com.trainibit.labs.spring_boot_hibernate.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookService {
    void saveBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    void updateBook(Long id, Book book);
    void deleteBook(Long id);
}
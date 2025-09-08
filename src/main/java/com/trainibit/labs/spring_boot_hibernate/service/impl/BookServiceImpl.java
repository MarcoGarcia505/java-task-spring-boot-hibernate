package com.trainibit.labs.spring_boot_hibernate.service.impl;

import com.trainibit.labs.spring_boot_hibernate.model.Book;
import com.trainibit.labs.spring_boot_hibernate.service.BookService;
import com.trainibit.labs.spring_boot_hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    // Save book
    @Override
    public void saveBook(Book book) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();

        session.save(book);

        transaction.commit();
    }

    // Get book by id
    @Override
    public Book getBookById(Long id) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();

        Book book = session.get(Book.class, id);

        transaction.commit();

        return book;
    }

    // Get all books
    @Override
    public List<Book> getAllBooks() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();

        List<Book> books = session.createQuery("FROM Book", Book.class).getResultList();

        transaction.commit();

        return books;
    }

    // Update book
    @Override
    public void updateBook(Long id, Book book) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();

        Book bookSession = session.get(Book.class, id);

        if (book != null) {
            bookSession.setTitle(book.getTitle());
            bookSession.setPrice(book.getPrice());
            session.update(bookSession);
        }

        transaction.commit();
    }

    // Delete book
    @Override
    public void deleteBook(Long id) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();

        Book book = session.get(Book.class, id);

        if (book != null) {
            session.delete(book);
        }

        transaction.commit();
    }
}
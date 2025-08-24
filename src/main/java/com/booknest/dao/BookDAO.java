package com.booknest.dao;

import com.booknest.model.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class BookDAO {
    private final SessionFactory sessionFactory;

    public BookDAO() {
        this.sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Book.class)
                .buildSessionFactory();
    }


    public void saveBook(Book book) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(book); // Insert new book
            session.getTransaction().commit();
        }
    }


    public List<Book> getAllBooks() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Book", Book.class).getResultList();
        }
    }


    public Book getBookById(Long bookId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Book.class, bookId); // Returns null if not found
        }
    }


    public void updateBook(Book book) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.merge(book); // Updates existing book
            session.getTransaction().commit();
        }
    }

    public void deleteBook(Long bookId) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Book book = session.get(Book.class, bookId);
            if (book != null) {
                session.remove(book); // Deletes the book
            }
            session.getTransaction().commit();
        }
    }

    public void close() {
        sessionFactory.close();
    }
}
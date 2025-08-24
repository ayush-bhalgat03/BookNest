package com.booknest.test;

import com.booknest.dao.BookDAO;
import com.booknest.model.Book;
import java.util.List;

public class HibernateTest {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();

        System.out.println("--- All Books ---");
        List<Book> books = bookDAO.getAllBooks();
        books.forEach(System.out::println);

        System.out.println("\n--- Book with ID=1 ---");
        Book book = bookDAO.getBookById(1L);
        System.out.println(book);

        if (book != null) {
            book.setPrice(9.99); // Discount price!
            bookDAO.updateBook(book);
            System.out.println("\n--- Updated Book ---");
            System.out.println(bookDAO.getBookById(1L));
        }

        bookDAO.deleteBook(2L);
        System.out.println("\n--- After Deletion ---");
        bookDAO.getAllBooks().forEach(System.out::println);

        bookDAO.close();
    }
}
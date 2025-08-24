package com.booknest.test;

import com.booknest.dao.BookDAO;
import com.booknest.model.Book;

import java.util.List;

public class TestBookDao {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();

        try {
            List<Book> books = bookDAO.getAllBooks();
            System.out.println("Found " + books.size() + " books:");
            for (Book book : books) {
                System.out.println(book);
            }
        } finally {
            bookDAO.close();
        }
    }
}

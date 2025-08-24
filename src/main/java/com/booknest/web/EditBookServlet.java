package com.booknest.web;

import com.booknest.dao.BookDAO;
import com.booknest.model.Book;
import com.booknest.model.User;
import com.booknest.model.User.Role;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/edit-book")
public class EditBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null || user.getRole() != User.Role.ADMIN) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        Long bookId = Long.parseLong(request.getParameter("id"));
        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookById(bookId);
        bookDAO.close();

        if (book == null) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        request.setAttribute("book", book);
        request.getRequestDispatcher("/WEB-INF/edit-book.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if the user is logged in and is an admin
        User user = (User) request.getSession().getAttribute("user");
        if (user == null || user.getRole() != User.Role.ADMIN) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        Long bookId = Long.parseLong(request.getParameter("bookId"));
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");
        int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));

        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookById(bookId);
        if (book != null) {
            book.setTitle(title);
            book.setAuthor(author);
            book.setPrice(price);
            book.setDescription(description);
            book.setStockQuantity(stockQuantity);
            bookDAO.updateBook(book);
        }
        bookDAO.close();

        HttpSession session = request.getSession();
        session.setAttribute("successMessage", "Book updated successfully!");
        response.sendRedirect(request.getContextPath() + "/books");
    }
}

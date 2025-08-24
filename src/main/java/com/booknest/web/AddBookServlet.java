package com.booknest.web;

import com.booknest.dao.BookDAO;
import com.booknest.model.Book;
import com.booknest.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/add-book")
public class AddBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null || user.getRole() != User.Role.ADMIN) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/add-book.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null || user.getRole() != User.Role.ADMIN) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");
        int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));

        Book book = new Book(title, author, price, description, stockQuantity);
        BookDAO bookDAO = new BookDAO();
        bookDAO.saveBook(book);
        bookDAO.close();

        HttpSession session = request.getSession();
        session.setAttribute("successMessage", "Book added successfully!");
        response.sendRedirect(request.getContextPath() + "/books");
    }
}

package com.booknest.web;

import com.booknest.dao.BookDAO;
import com.booknest.model.Book;
import com.booknest.util.HibernateUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.io.IOException;
import java.util.List;
@WebServlet("/user-dashboard")
public class BookListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        BookDAO bookDAO = new BookDAO();
        List<Book> books = bookDAO.getAllBooks();
        bookDAO.close();

        req.setAttribute("books", books);
        req.getRequestDispatcher("user-dashboard.jsp").forward(req, resp);
    }
}

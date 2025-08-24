package com.booknest.web;

import com.booknest.dao.BookDAO;
import com.booknest.model.Book;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/books")
public class ListBooksServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String successMessage = (String) session.getAttribute("successMessage");
        if (successMessage != null) {
            request.setAttribute("successMessage", successMessage);
            session.removeAttribute("successMessage");
        }


        BookDAO bookDAO = new BookDAO();
        List<Book> books = bookDAO.getAllBooks();
        bookDAO.close();


        request.setAttribute("books", books);
        request.getRequestDispatcher("/WEB-INF/list-books.jsp").forward(request, response);
    }
}
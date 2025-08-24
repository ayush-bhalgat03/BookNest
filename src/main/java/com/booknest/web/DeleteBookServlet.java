package com.booknest.web;

import com.booknest.dao.BookDAO;
import com.booknest.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/delete-book")
public class DeleteBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null || user.getRole() != User.Role.ADMIN) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        try {
            Long bookId = Long.parseLong(request.getParameter("id"));

            BookDAO bookDAO = new BookDAO();
            bookDAO.deleteBook(bookId);
            bookDAO.close();

            HttpSession session = request.getSession();
            session.setAttribute("successMessage", "Book deleted successfully!");
        } catch (Exception e) {
            HttpSession session = request.getSession();
            session.setAttribute("errorMessage", "Delete failed: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/books");
    }
}

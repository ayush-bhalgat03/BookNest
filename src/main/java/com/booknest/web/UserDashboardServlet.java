package com.booknest.web;

import com.booknest.dao.BookDAO;
import com.booknest.dao.CartDAO;
import com.booknest.model.Book;
import com.booknest.model.Cart;
import com.booknest.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class UserDashboardServlet extends HttpServlet {
    private BookDAO bookDAO;
    private CartDAO cartDAO;

    @Override
    public void init() throws ServletException {
        bookDAO = new BookDAO();
        cartDAO = new CartDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<Book> books = bookDAO.getAllBooks();
        request.setAttribute("books", books);


        String message = (String) session.getAttribute("message");
        String error = (String) session.getAttribute("error");
        if (message != null) {
            request.setAttribute("message", message);
            session.removeAttribute("message");
        }
        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute("error");
        }

        request.getRequestDispatcher("/WEB-INF/views/user/user-dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("addToCart".equals(action)) {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            User user = (User) session.getAttribute("user");
            long bookId = Long.parseLong(request.getParameter("bookId"));

            Book book = bookDAO.getBookById(bookId);
            if (book == null) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }


            Cart cart = new Cart();
            cart.setUserId(user.getUserId());
            cart.setUsername(user.getUsername());
            cart.setBookId(book.getBookId());
            cart.setTitle(book.getTitle());
            cart.setAuthor(book.getAuthor());
            cart.setPrice(book.getPrice());

            boolean success = cartDAO.addToCart(cart);

            if (success) {
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    public void destroy() {
        if (bookDAO != null) bookDAO.close();

    }
}

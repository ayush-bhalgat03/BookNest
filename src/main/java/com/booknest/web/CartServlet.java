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

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private CartDAO cartDAO;
    private BookDAO bookDAO;

    @Override
    public void init() {
        cartDAO = new CartDAO();
        bookDAO = new BookDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("addToCart".equals(action)) {
            try {
                HttpSession session = request.getSession(false);
                if (session == null || session.getAttribute("user") == null) {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    return;
                }

                User user = (User) session.getAttribute("user");
                long bookId = Long.parseLong(request.getParameter("bookId"));
                Book book = bookDAO.getBookById(bookId);

                if (book == null) {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                Cart cart = new Cart(user.getUserId(), user.getUsername(), book.getBookId(),
                        book.getTitle(), book.getAuthor(), book.getPrice());

                boolean added = cartDAO.addToCart(cart);
                if (added) {
                    response.setStatus(HttpServletResponse.SC_OK);
                } else {
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                }

            } catch (Exception e) {
                e.printStackTrace();
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        List<Cart> cartItems = cartDAO.getCartItemsByUserId(user.getUserId());


        double totalPrice = 0;
        if (cartItems != null) {
            for (Cart c : cartItems) {
                totalPrice += c.getPrice();
            }
        }

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("totalPrice", totalPrice);

        request.getRequestDispatcher("/WEB-INF/views/user/cart.jsp").forward(request, response);
    }

}

package com.booknest.web;

import com.booknest.dao.CartDAO;
import com.booknest.dao.OrderDAO;
import com.booknest.model.Cart;
import com.booknest.model.Order;
import com.booknest.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private CartDAO cartDAO;
    private OrderDAO orderDAO;

    @Override
    public void init() {
        cartDAO = new CartDAO();
        orderDAO = new OrderDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/user/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String paymentMode = request.getParameter("paymentMode");

        if (name == null || address == null || paymentMode == null ||
                name.isEmpty() || address.isEmpty() || paymentMode.isEmpty()) {
            request.setAttribute("error", "Please fill all the fields.");
            request.getRequestDispatcher("/WEB-INF/views/user/checkout.jsp").forward(request, response);
            return;
        }

        List<Cart> cartItems = cartDAO.getCartItemsByUserId(user.getUserId());
        if (cartItems == null || cartItems.isEmpty()) {
            request.setAttribute("error", "Your cart is empty.");
            request.getRequestDispatcher("/WEB-INF/views/user/checkout.jsp").forward(request, response);
            return;
        }

        String bookDetails = cartItems.stream()
                .map(c -> c.getTitle() + " by " + c.getAuthor())
                .collect(Collectors.joining(", "));

        double totalAmount = cartItems.stream()
                .mapToDouble(Cart::getPrice)
                .sum();

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setUsername(user.getUsername());
        order.setName(name);
        order.setAddress(address);
        order.setPaymentMode(paymentMode);
        order.setBookDetails(bookDetails);
        order.setTotalAmount(totalAmount);

        boolean orderSaved = orderDAO.saveOrder(order);
        if (orderSaved) {
            cartDAO.clearCartByUserId(user.getUserId());
            response.sendRedirect(request.getContextPath() + "/dashboard?message=Order placed successfully!");
        } else {
            request.setAttribute("error", "Failed to place order. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/user/checkout.jsp").forward(request, response);
        }
    }
}

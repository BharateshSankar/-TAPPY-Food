package com.food.servlets;

import java.io.IOException;

import com.tap.DAOImpl.orderDAOImpl;
import com.tap.DAOImpl.orderItemDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkoutServlet")
public class checkoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                           HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Get logged-in user
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login.html");
            return;
        }

        // Get restaurant ID
        Integer restaurantIdObj =
                (Integer) session.getAttribute("restaurantId");

        if (restaurantIdObj == null) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        int restaurantId = restaurantIdObj;

        // Get grand total
        Double grandTotalObj =
                (Double) session.getAttribute("grandTotal");

        if (grandTotalObj == null) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        double grandTotal = grandTotalObj;

        // Get cart
        Cart cart =
                (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        // Get delivery address
        String deliveryAddress =
                req.getParameter("address");

        if (deliveryAddress == null ||
                deliveryAddress.trim().isEmpty()) {

            resp.sendRedirect("checkout.jsp");
            return;
        }

        // Get payment method
        String paymentMethod =
                req.getParameter("payment");

        if (paymentMethod == null ||
                paymentMethod.trim().isEmpty()) {

            resp.sendRedirect("checkout.jsp");
            return;
        }

        // Get user ID
        int userId = user.getUserId();

        // Create Order
        Order order = new Order(
                userId,
                restaurantId,
                grandTotal,
                "PLACED",
                paymentMethod,
                deliveryAddress
        );

        // Save Order
        orderDAOImpl orderDAO =
                new orderDAOImpl();

        int orderId =
                orderDAO.addOrder(order);

        // Check whether order was created
        if (orderId == 0) {
            resp.sendRedirect("checkout.jsp");
            return;
        }

        // Save Order Items
        orderItemDAOImpl orderItemDAO =
                new orderItemDAOImpl();

        for (CartItem cartItem :
                cart.getItems().values()) {

            int menuItemId =
                    cartItem.getMenuId();

            int quantity =
                    cartItem.getQty();

            double price =
                    cartItem.getPrice();

            OrderItem orderItem =
                    new OrderItem(
                            orderId,
                            menuItemId,
                            quantity,
                            price
                    );

            orderItemDAO.addOrderItem(orderItem);
        }

        // Clear cart
        session.removeAttribute("cart");
        session.removeAttribute("restaurantId");
        session.removeAttribute("grandTotal");

        // Go to confirmation page
        resp.sendRedirect("orderConfirmation.html");
    }
}
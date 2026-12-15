package com.food.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.orderDAOImpl;
import com.tap.model.Order;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myOrders")
public class MyOrdersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Get logged-in user
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login.html");
            return;
        }

        // Get user ID
        int userId = user.getUserId();

        // Debug
        System.out.println("Logged-in User: " + user.getUserName());
        System.out.println("Logged-in User ID: " + userId);

        // Get orders from database
        orderDAOImpl orderDAO = new orderDAOImpl();

        List<Order> orders =
                orderDAO.getOrdersByUser(userId);

        // Debug
        System.out.println("Number of Orders: " + orders.size());

        // Send orders to JSP
        req.setAttribute("orders", orders);

        // Open My Orders page
        req.getRequestDispatcher("myOrders.jsp")
           .forward(req, resp);
    }
}
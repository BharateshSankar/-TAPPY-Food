package com.food.servlets;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.DAOImpl.userDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        userDAOImpl userDAOImpl = new userDAOImpl();

        User user = userDAOImpl.getUserByEmail(email);

        // Check if user is registered
        if (user == null) {
            resp.sendRedirect("login.html?error=Please+Sign+Up+First");
            return;
        }

        String dbpassword = user.getPassword();

        // Check password
        if (BCrypt.checkpw(password, dbpassword)) {

            HttpSession session = req.getSession();

            session.setAttribute("user", user);

            resp.sendRedirect("restaurant");
        }
        else {
            resp.sendRedirect("login.html?error=Invalid+Password");
        }
    }
}
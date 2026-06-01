package com.example.webtask4.controller;

import com.example.webtask4.model.User;
import com.example.webtask4.service.UserService;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService service = new UserService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String login = req.getParameter("login");
        String password = req.getParameter("password");

        User user = service.login(login, password);

        if (user != null) {
            req.getSession().setAttribute("user", user);
            resp.sendRedirect("profile");
        } else {
            resp.sendRedirect("login");
        }
    }
}
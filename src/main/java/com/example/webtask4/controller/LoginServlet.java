package com.example.webtask4.controller;

import com.example.webtask4.service.UserService;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String LOGIN = "login";
    private static final String PASSWORD = "password";
    private static final String LOGIN_PAGE = "/WEB-INF/jsp/login.jsp";

    private final UserService service = new UserService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher(LOGIN_PAGE).forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String login = req.getParameter(LOGIN);
        String password = req.getParameter(PASSWORD);

        service.login(login, password).ifPresentOrElse(user -> {
            req.getSession().setAttribute("user", user);
            try {
                resp.sendRedirect("profile");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }, () -> {
            try {
                resp.sendRedirect("login");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
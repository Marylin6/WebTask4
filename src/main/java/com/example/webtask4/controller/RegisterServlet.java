package com.example.webtask4.controller;

import com.example.webtask4.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService service = new UserService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.sendRedirect("jsp/register.jsp");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        service.register(
                req.getParameter("login"),
                req.getParameter("password")
        );

        resp.sendRedirect("login");
    }
}
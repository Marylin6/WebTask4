package com.example.webtask4.controller;

import com.example.webtask4.dao.impl.OrderDaoImpl;
import com.example.webtask4.model.Order;
import com.example.webtask4.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private final OrderDaoImpl orderDao = new OrderDaoImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = (User) req.getSession().getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login");
            return;
        }

        req.setAttribute("orders", orderDao.findByUserId(user.getId()));
        req.getRequestDispatcher("/jsp/profile.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        User user = (User) req.getSession().getAttribute("user");

        String product = req.getParameter("product");

        orderDao.save(new Order(0, user.getId(), product));

        resp.sendRedirect("profile");
    }
}

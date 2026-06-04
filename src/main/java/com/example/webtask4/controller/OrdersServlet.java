package com.example.webtask4.controller;

import com.example.webtask4.constant.AttributeConstant;
import com.example.webtask4.constant.PageConstant;
import com.example.webtask4.model.User;
import com.example.webtask4.service.OrderService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@WebServlet("/orders")
public class OrdersServlet extends HttpServlet {

    private static final Logger logger = LogManager.getLogger(); //ADD LOGS

    private static final String LOGIN_URL = "login";

    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        User user =
                (User) req.getSession()
                        .getAttribute(
                                AttributeConstant.USER
                        );

        if (user == null) {
            resp.sendRedirect(LOGIN_URL);
            return;
        }

        req.setAttribute(
                AttributeConstant.ORDERS,
                orderService.findByUserId(
                        user.getId()
                )
        );

        req.getRequestDispatcher(
                PageConstant.ORDERS
        ).forward(req, resp);
    }
}
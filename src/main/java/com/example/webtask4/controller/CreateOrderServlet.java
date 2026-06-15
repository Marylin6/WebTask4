package com.example.webtask4.controller;

import com.example.webtask4.constant.AttributeConstant;
import com.example.webtask4.constant.ParameterConstant;
import com.example.webtask4.model.User;
import com.example.webtask4.service.OrderService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/order/add")
public class CreateOrderServlet extends HttpServlet {

    private static final String ORDERS_URL = "/orders";
    private final OrderService orderService = new OrderService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        User user =
                (User) req.getSession()
                        .getAttribute(
                                AttributeConstant.USER
                        );

        String productName =
                req.getParameter(
                        ParameterConstant.PRODUCT_NAME
                );

        orderService.createOrder(
                user.getId(),
                productName
        );

        resp.sendRedirect(req.getContextPath() + ORDERS_URL);
    }
}
package com.example.webtask4.controller;

import com.example.webtask4.constant.ParameterConstant;
import com.example.webtask4.service.OrderService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/order/delete")
public class CancelOrderServlet extends HttpServlet {

    private static final String ORDERS_URL = "/orders";

    private final OrderService orderService =
            new OrderService();

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        int orderId =
                Integer.parseInt(
                        req.getParameter(
                                ParameterConstant.ORDER_ID
                        )
                );

        orderService.delete(orderId);

        resp.sendRedirect(req.getContextPath() + ORDERS_URL);
    }
}
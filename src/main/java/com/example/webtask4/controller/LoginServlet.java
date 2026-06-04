package com.example.webtask4.controller;

import com.example.webtask4.constant.AttributeConstant;
import com.example.webtask4.constant.PageConstant;
import com.example.webtask4.constant.ParameterConstant;
import com.example.webtask4.model.User;
import com.example.webtask4.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final Logger logger = LogManager.getLogger();

    private static final String ORDERS_URL = "orders";
    private static final String LOGIN_URL = "login";

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher(PageConstant.LOGIN)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String login = req.getParameter(ParameterConstant.LOGIN);
        String password = req.getParameter(ParameterConstant.PASSWORD);

        Optional<User> userOptional = userService.login(login, password);

        if (userOptional.isPresent()) {

            req.getSession()
                    .setAttribute(
                            AttributeConstant.USER,
                            userOptional.get()
                    );

            logger.info("User {} logged in", login);
            resp.sendRedirect(ORDERS_URL);
        } else {

            logger.warn(
                    "Failed login attempt for {}",
                    login
            );
            resp.sendRedirect(LOGIN_URL);
        }
    }
}
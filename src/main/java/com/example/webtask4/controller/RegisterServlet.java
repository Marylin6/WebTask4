package com.example.webtask4.controller;

import com.example.webtask4.constant.AttributeConstant;
import com.example.webtask4.constant.PageConstant;
import com.example.webtask4.constant.ParameterConstant;
import com.example.webtask4.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final Logger logger = LogManager.getLogger();

    private static final String LOGIN_URL = "/login";
    private final UserService userService =  new UserService();

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher(PageConstant.REGISTER)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String login = req.getParameter(ParameterConstant.LOGIN);
        String password = req.getParameter(ParameterConstant.PASSWORD);

        boolean success = userService.register(login, password);

        if (success) {
            resp.sendRedirect(req.getContextPath() + LOGIN_URL);
        }
        else {
            req.setAttribute(
                    AttributeConstant.ERROR,
                    "User with this login already exists"
            );

            req.getRequestDispatcher(PageConstant.REGISTER)
                    .forward(req, resp);
        }

        logger.info(
                "New user registered: {}",
                login
        );
    }
}
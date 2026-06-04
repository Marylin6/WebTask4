package com.example.webtask4.controller;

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

    private static final String LOGIN_URL = "login";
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
            throws IOException {

        String login = req.getParameter(ParameterConstant.LOGIN);
        String password = req.getParameter(ParameterConstant.PASSWORD);

        userService.register(login, password);

        logger.info(
                "New user registered: {}",
                login
        );

        resp.sendRedirect(LOGIN_URL);
    }
}
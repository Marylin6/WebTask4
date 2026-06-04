package com.example.webtask4.controller;

import com.example.webtask4.constant.AttributeConstant;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    private static final Logger logger = LogManager.getLogger();

    private static final String LOGIN_URL = "login";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session != null) {
            Object user = session.getAttribute(AttributeConstant.USER);

            logger.info(
                    "User logged out: {}",
                    user
            );
            session.invalidate();
        }

        resp.sendRedirect(LOGIN_URL);
    }
}
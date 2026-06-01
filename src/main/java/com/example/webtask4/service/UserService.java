package com.example.webtask4.service;

import com.example.webtask4.dao.impl.UserDaoImpl;
import com.example.webtask4.model.User;

public class UserService {

    private final UserDaoImpl userDao = new UserDaoImpl();

    public User login(String login, String password) {
        User user = userDao.findByLogin(login);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public void register(String login, String password) {
        userDao.save(new User(0, login, password));
    }
}
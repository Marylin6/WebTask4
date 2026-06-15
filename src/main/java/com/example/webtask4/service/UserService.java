package com.example.webtask4.service;

import com.example.webtask4.dao.UserDao;
import com.example.webtask4.dao.impl.UserDaoImpl;
import com.example.webtask4.model.User;
import com.example.webtask4.util.PasswordUtil;

import java.util.Optional;

public class UserService {

    private final UserDao userDao = new UserDaoImpl();

    public Optional<User> login(String login, String password) {
        Optional<User> userOpt = userDao.findByLogin(login);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (PasswordUtil.verify(password, user.getPasswordHash())) {
                return Optional.of(user);
            }
        }

        return Optional.empty();
    }

    public boolean register(String login, String password) {

        Optional<User> user = userDao.findByLogin(login);
        if (user.isPresent()) {
            return false;
        }
        String hash = PasswordUtil.hash(password);
        userDao.save(new User(0, login, hash));
        return true;
    }
}
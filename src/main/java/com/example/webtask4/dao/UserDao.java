package com.example.webtask4.dao;

import com.example.webtask4.model.User;

public interface UserDao {
    User findByLogin(String login);
    void save(User user);
}
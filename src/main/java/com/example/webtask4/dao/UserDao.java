package com.example.webtask4.dao;

import com.example.webtask4.model.User;

import java.util.Optional;

public interface UserDao {
    Optional<User> findByLogin(String login);
    void save(User user);
}
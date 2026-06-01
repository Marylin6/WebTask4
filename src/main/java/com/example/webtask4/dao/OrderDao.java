package com.example.webtask4.dao;

import com.example.webtask4.model.Order;

import java.util.List;

public interface OrderDao {
    void save(Order order);
    List<Order> findByUserId(int userId);
}
package com.example.webtask4.dao;

import com.example.webtask4.model.Order;

import java.util.List;

public interface OrderDao {
    List<Order> findByUserId(int userId);
    void save(Order order);
    void delete(int orderId);
}
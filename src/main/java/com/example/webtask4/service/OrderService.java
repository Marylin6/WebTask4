package com.example.webtask4.service;

import com.example.webtask4.dao.OrderDao;
import com.example.webtask4.dao.impl.OrderDaoImpl;
import com.example.webtask4.model.Order;

import java.util.List;

public class OrderService {

    private final OrderDao orderDao = new OrderDaoImpl();

    public List<Order> findByUserId(int userId) {
        return orderDao.findByUserId(userId);
    }

    public void createOrder(
            int userId,
            String productName) {

        orderDao.save(
                new Order(0, userId, productName)
        );
    }

    public void delete(int orderId) {
        orderDao.delete(orderId);
    }
}
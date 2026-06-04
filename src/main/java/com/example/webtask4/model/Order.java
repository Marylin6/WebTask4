package com.example.webtask4.model;

public class Order {

    private int id;
    private int userId;
    private String productName;

    public Order() {
    }

    public Order(int id, int userId, String productName) {

        this.id = id;
        this.userId = userId;
        this.productName = productName;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getProductName() {
        return productName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}
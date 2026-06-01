package com.example.webtask4.model;

public class Order {
    private int id;
    private int userId;
    private String product;

    public Order() {}

    public Order(int id, int userId, String product) {
        this.id = id;
        this.userId = userId;
        this.product = product;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getProduct() { return product; }
}
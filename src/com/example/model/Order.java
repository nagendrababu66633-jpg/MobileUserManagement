package com.example.model;

public class Order {

private int id;
private int userId;
private int productId;

public Order(int id, int userId, int productId) {
    this.id = id;
    this.userId = userId;
    this.productId = productId;
}

public int getId() {
    return id;
}

public int getUserId() {
    return userId;
}

public int getProductId() {
    return productId;
}

@Override
public String toString() {
    return "Order{" +
            "id=" + id +
            ", userId=" + userId +
            ", productId=" + productId +
            '}';
}
}
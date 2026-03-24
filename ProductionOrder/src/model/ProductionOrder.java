package model;

import java.time.LocalDateTime;

public class ProductionOrder {
    private String orderNumber;
    private String partNumber;
    private String description;
    private int quantity;
    private OrderStatus orderStatus;
    private LocalDateTime createdAt;

    public ProductionOrder(String orderNumber, String partNumber, String description, int quantity) {
        this.orderNumber = orderNumber;
        this.partNumber = partNumber;
        this.description = description;
        this.quantity = quantity;
        this.orderStatus = OrderStatus.CREATED;
        this.createdAt = LocalDateTime.now();
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
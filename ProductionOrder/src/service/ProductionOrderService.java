package service;

import model.OrderStatus;
import model.ProductionOrder;

import java.util.ArrayList;

public class ProductionOrderService {
    private ArrayList<ProductionOrder> orders = new ArrayList<>();

    public void addOrder(ProductionOrder order) {
        orders.add(order);
    }

    public ArrayList<ProductionOrder> getAllOrders() {
        return orders;
    }

    public void updateStatus(ProductionOrder order, OrderStatus status) {
        order.setOrderStatus(status);
    }
}
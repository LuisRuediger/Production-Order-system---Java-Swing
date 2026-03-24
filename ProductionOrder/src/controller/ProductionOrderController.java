package controller;

import model.OrderStatus;
import model.ProductionOrder;
import service.ProductionOrderService;

import java.util.ArrayList;

public class ProductionOrderController {
    private ProductionOrderService service = new ProductionOrderService();
    private int orderCount = 0;

    public void createOrder(String partNumber, String description, int quantity) {
        orderCount++;
        String orderNumberFormatted = "ORD-" + orderCount;
        ProductionOrder productionOrder = new ProductionOrder(orderNumberFormatted, partNumber, description, quantity);

        service.addOrder(productionOrder);
    }

    public ArrayList<ProductionOrder> getOrders() {
        return service.getAllOrders();
    }

    public void updateOrderStatus(ProductionOrder order, OrderStatus status) {
        service.updateStatus(order, status);
    }

}
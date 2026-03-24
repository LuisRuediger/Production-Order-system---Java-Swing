package view;

import controller.ProductionOrderController;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        ProductionOrderController productionOrderController = new ProductionOrderController();
        OrderTablePanel tablePanel = new OrderTablePanel(productionOrderController);
        OrderFormPanel formPanel = new OrderFormPanel(tablePanel, productionOrderController);

        setTitle("Production Order System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(formPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        setVisible(true);
    }

}
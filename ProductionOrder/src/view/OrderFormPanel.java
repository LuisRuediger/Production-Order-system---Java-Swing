package view;

import controller.ProductionOrderController;

import javax.swing.*;
import java.awt.*;

public class OrderFormPanel extends JPanel {
    private ProductionOrderController productionOrderController;
    private OrderTablePanel orderTablePanel;
    private JTextField partNumberField = new JTextField(20);
    private JTextField descriptionField = new JTextField(20);
    private JTextField quantityField = new JTextField(20);
    private JButton newOrderButton = new JButton("Nova Ordem");
    private JButton sendOrderButton = new JButton("Enviar");

    public OrderFormPanel(OrderTablePanel orderTablePanel, ProductionOrderController productionOrderController) {
        this.orderTablePanel = orderTablePanel;
        this.productionOrderController = productionOrderController;
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Part Number: "));
        add(partNumberField);
        add(new JLabel("Description"));
        add(descriptionField);
        add(new JLabel("Quantity"));
        add(quantityField);
        add(new JLabel("Status"));
        add(new JLabel("CREATED"));
        add(newOrderButton);
        add(sendOrderButton);

        sendOrderButton.addActionListener(e -> {
            String partNumberFieldValue = partNumberField.getText();
            String descriptionFieldValue = descriptionField.getText();
            String quantityFieldValue = quantityField.getText();

            if (partNumberFieldValue.isEmpty()) {
                JOptionPane.showMessageDialog(null, "The field Partnumber is empty");
                return;
            }

            if (descriptionFieldValue.isEmpty()) {
                JOptionPane.showMessageDialog(null, "The field Description is empty");
                return;
            }

            if (quantityFieldValue.isEmpty()) {
                JOptionPane.showMessageDialog(null, "The field Quantity is empty");
                return;
            }

            productionOrderController.createOrder(partNumberFieldValue, descriptionFieldValue, Integer.parseInt(quantityFieldValue));

            orderTablePanel.updateTable(productionOrderController.getOrders());

            partNumberField.setText("");
            descriptionField.setText("");
            quantityField.setText("");

        });
    }
}
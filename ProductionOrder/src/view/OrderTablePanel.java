package view;

import controller.ProductionOrderController;
import model.OrderStatus;
import model.ProductionOrder;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class OrderTablePanel extends JPanel {
    private ProductionOrderController productionOrderController;
    private DefaultTableModel tableModel = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable table = new JTable(tableModel);
    private JButton updateStatusButton = new JButton("Update Status");

    OrderTablePanel(ProductionOrderController productionOrderController) {
        this.productionOrderController = productionOrderController;

        tableModel.addColumn("Order Number");
        tableModel.addColumn("Part Number");
        tableModel.addColumn("Description");
        tableModel.addColumn("Quantity");
        tableModel.addColumn("Status");

        add(updateStatusButton);

        add(new JScrollPane(table));

        updateStatusButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Row was not selected");
                return;
            }

            ProductionOrder order = productionOrderController.getOrders().get(selectedRow);

            if (order.getOrderStatus().ordinal() >= 3 ){
                JOptionPane.showMessageDialog(null, "Order is already finished");
                return;
            } else {
                int index = order.getOrderStatus().ordinal();
                index++;
                OrderStatus status = OrderStatus.values()[index];
                order.setOrderStatus(status);
                updateTable(productionOrderController.getOrders());
            }
        });
    }

    public void updateTable(ArrayList<ProductionOrder> orders) {
        tableModel.setRowCount(0);

        for (ProductionOrder order : orders) {
            tableModel.addRow(new Object[] {
                    order.getOrderNumber(),
                    order.getPartNumber(),
                    order.getDescription(),
                    order.getQuantity(),
                    order.getOrderStatus()
            });
        }

    }

}
package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.nadeetradingcompany.dto.*;
import lk.ijse.nadeetradingcompany.model.OrderModel;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import lk.ijse.nadeetradingcompany.view.tdm.OrderItemTM;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

public class OrderController {

    @FXML private TextField txtOrderId, txtQty;
    @FXML private Label lblOrderDate, lblCustomerName, lblItemName, lblUnitPrice, lblQtyOnHand, lblNetTotal;
    @FXML private ComboBox<String> cmbCustomerId, cmbItemId;

    @FXML private TableView<OrderItemTM> tblOrderCart;
    @FXML private TableColumn<OrderItemTM, String> colItemId, colDescription;
    @FXML private TableColumn<OrderItemTM, Integer> colQty;
    @FXML private TableColumn<OrderItemTM, Double> colUnitPrice, colTotal;

    private final OrderModel orderModel = new OrderModel();
    private final ObservableList<OrderItemTM> cartList = FXCollections.observableArrayList();

    public void initialize() {
        lblOrderDate.setText(LocalDate.now().toString());
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        tblOrderCart.setItems(cartList);

        loadCustomerIds();
        loadItemIds();
        generateNextOrderId();
    }

    private void generateNextOrderId() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1");
            if (rst.next()) {
                String lastId = rst.getString(1);
                int nextIdNum = Integer.parseInt(lastId.substring(1)) + 1;
                txtOrderId.setText(String.format("O%03d", nextIdNum));
            } else {
                txtOrderId.setText("O001");
            }
        } catch (Exception e) {
            txtOrderId.setText("O001");
        }
    }

    @FXML
    void btnAddToCartOnAction(ActionEvent event) {
        if (cmbItemId.getValue() == null || txtQty.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select an item and enter quantity!").show();
            return;
        }

        String itemId = cmbItemId.getValue();
        String description = lblItemName.getText();
        int qty = Integer.parseInt(txtQty.getText());
        double unitPrice = Double.parseDouble(lblUnitPrice.getText());
        double total = qty * unitPrice;

        for (OrderItemTM tm : cartList) {
            if (tm.getItemId().equals(itemId)) {
                tm.setQty(tm.getQty() + qty);
                tm.setTotal(tm.getQty() * unitPrice);
                tblOrderCart.refresh();
                calculateTotal();
                return;
            }
        }

        cartList.add(new OrderItemTM(itemId, description, qty, unitPrice, total));
        calculateTotal();
    }

    private void calculateTotal() {
        double netTotal = 0;
        for (OrderItemTM tm : cartList) {
            netTotal += tm.getTotal();
        }
        lblNetTotal.setText(String.format("%.2f", netTotal));
    }

    @FXML
    void btnPlaceOrderOnAction(ActionEvent event) {
        if (cartList.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Cart is empty!").show();
            return;
        }

        ArrayList<OrderDetailsDTO> details = new ArrayList<>();
        for (OrderItemTM tm : cartList) {
            details.add(new OrderDetailsDTO(txtOrderId.getText(), tm.getItemId(), tm.getQty(), tm.getUnitPrice()));
        }

        try {
            OrderDTO orderDTO = new OrderDTO(txtOrderId.getText(), cmbCustomerId.getValue(), lblOrderDate.getText(), details);
            if (orderModel.placeOrder(orderDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Order Placed Successfully!").show();
                cartList.clear();
                lblNetTotal.setText("0.00");
                generateNextOrderId();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadCustomerIds() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT cus_id FROM customer");
            cmbCustomerId.getItems().clear();
            while (rst.next()) cmbCustomerId.getItems().add(rst.getString(1));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadItemIds() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT item_id FROM item");
            cmbItemId.getItems().clear();
            while (rst.next()) cmbItemId.getItems().add(rst.getString(1));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void cmbCustomerOnAction(ActionEvent event) {
        try {
            ResultSet rst = CrudUtil.execute("SELECT name FROM customer WHERE cus_id=?", cmbCustomerId.getValue());
            if (rst.next()) lblCustomerName.setText(rst.getString(1));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void cmbItemOnAction(ActionEvent event) {
        try {
            ResultSet rst = CrudUtil.execute("SELECT name, price, qty FROM item WHERE item_id=?", cmbItemId.getValue());
            if (rst.next()) {
                lblItemName.setText(rst.getString(1));
                lblUnitPrice.setText(rst.getString(2));
                lblQtyOnHand.setText(rst.getString(3));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
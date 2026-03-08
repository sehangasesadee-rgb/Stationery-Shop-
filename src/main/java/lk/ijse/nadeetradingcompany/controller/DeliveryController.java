package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.nadeetradingcompany.dto.DeliveryDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DeliveryController {

    @FXML private TextField txtDeliveryId, txtAddress;
    @FXML private ComboBox<String> cmbOrderId;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TableView<DeliveryDTO> tblDelivery;
    @FXML private TableColumn<DeliveryDTO, String> colDeliveryId, colOrderId, colStatus, colAddress;

    public void initialize() {

        cmbStatus.setItems(FXCollections.observableArrayList("Pending", "Shipped", "Delivered"));
        colDeliveryId.setCellValueFactory(new PropertyValueFactory<>("deliveryId"));
        colOrderId.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        loadOrderIds();
        loadAllDeliveries();
        generateNextDeliveryId();
    }

    private void generateNextDeliveryId() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT delivery_id FROM delivery ORDER BY delivery_id DESC LIMIT 1");
            if (rst.next()) {
                String lastId = rst.getString(1);
                String substring = lastId.substring(1);
                int id = Integer.parseInt(substring);
                txtDeliveryId.setText(String.format("D%03d", (id + 1)));
            } else {
                txtDeliveryId.setText("D001");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadOrderIds() {
        try {
            cmbOrderId.getItems().clear();
            ResultSet rst = CrudUtil.execute("SELECT order_id FROM orders");
            while (rst.next()) {
                cmbOrderId.getItems().add(rst.getString(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadAllDeliveries() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT * FROM delivery");
            ObservableList<DeliveryDTO> deliveryList = FXCollections.observableArrayList();
            while (rst.next()) {
                deliveryList.add(new DeliveryDTO(
                        rst.getString(1),
                        rst.getString(2),
                        rst.getString(3),
                        rst.getString(4)
                ));
            }
            tblDelivery.setItems(deliveryList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        if (txtDeliveryId.getText().isEmpty() || cmbOrderId.getValue() == null || txtAddress.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
            return;
        }

        try {
            boolean isSaved = CrudUtil.execute("INSERT INTO delivery VALUES(?,?,?,?)",
                    txtDeliveryId.getText(), cmbOrderId.getValue(), cmbStatus.getValue(), txtAddress.getText());

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Delivery details added!").show();
                clearFields();
                loadAllDeliveries();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    void clearFields() {
        txtAddress.clear();
        cmbOrderId.getSelectionModel().clearSelection();
        cmbStatus.getSelectionModel().clearSelection();
        generateNextDeliveryId();
    }
}
package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.nadeetradingcompany.dto.PaymentDTO;
import lk.ijse.nadeetradingcompany.model.PaymentModel;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

public class PaymentController {
    @FXML private TextField txtPaymentId, txtAmount;
    @FXML private ComboBox<String> cmbOrderId, cmbMethod;
    @FXML private Label lblDate;
    @FXML private TableView<PaymentDTO> tblPayment;
    @FXML private TableColumn<PaymentDTO, String> colPayId, colOrderId, colDate, colMethod;
    @FXML private TableColumn<PaymentDTO, Double> colAmount;

    private final PaymentModel paymentModel = new PaymentModel();

    public void initialize() {
        lblDate.setText(LocalDate.now().toString());
        cmbMethod.setItems(FXCollections.observableArrayList("Cash", "Card", "Cheque"));
        colPayId.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        colOrderId.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colMethod.setCellValueFactory(new PropertyValueFactory<>("method"));

        loadOrderIds();
        loadAllPayments();
        getNextPaymentId();
    }

    private void getNextPaymentId() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT payment_id FROM payment ORDER BY payment_id DESC LIMIT 1");

            if (rst.next()) {
                String lastId = rst.getString(1);
                String substring = lastId.substring(1);
                int id = Integer.parseInt(substring);
                String nextId = String.format("P%03d", (id + 1));
                txtPaymentId.setText(nextId);
            } else {
                txtPaymentId.setText("P001");
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error generating next ID: " + e.getMessage()).show();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            if (txtPaymentId.getText().isEmpty() || cmbOrderId.getValue() == null || txtAmount.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
                return;
            }

            PaymentDTO dto = new PaymentDTO(
                    txtPaymentId.getText(),
                    cmbOrderId.getValue(),
                    Double.parseDouble(txtAmount.getText()),
                    lblDate.getText(),
                    cmbMethod.getValue()
            );

            if (paymentModel.savePayment(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Payment Processed Successfully!").show();
                loadAllPayments();
                btnResetOnAction(event);
                getNextPaymentId();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid amount format!").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        txtAmount.clear();
        cmbOrderId.getSelectionModel().clearSelection();
        cmbMethod.getSelectionModel().clearSelection();

        getNextPaymentId();
    }

    private void loadOrderIds() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT order_id FROM orders");
            cmbOrderId.getItems().clear();
            while (rst.next()) {
                cmbOrderId.getItems().add(rst.getString(1));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadAllPayments() {
        try {
            ArrayList<PaymentDTO> all = paymentModel.getAllPayments();
            tblPayment.setItems(FXCollections.observableArrayList(all));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
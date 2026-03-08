package lk.ijse.nadeetradingcompany.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class AdminDashboardController {

    @FXML private AnchorPane contentPane;

    public void initialize() {

        loadUI("DashboardHome.fxml");
    }

    @FXML void navigateToHome(ActionEvent event) { loadUI("DashboardHome.fxml"); }
    @FXML void navigateToCustomer(ActionEvent event) { loadUI("Customer.fxml"); }
    @FXML void navigateToItem(ActionEvent event) { loadUI("Item.fxml"); }
    @FXML void navigateToSupplier(ActionEvent event) { loadUI("Supplier.fxml"); }
    @FXML void navigateToOrders(ActionEvent event) { loadUI("Order.fxml"); }
    @FXML void navigateToPayment(ActionEvent event) { loadUI("Payment.fxml"); }
    @FXML void navigateToDelivery(ActionEvent event) { loadUI("Delivery.fxml"); }
    @FXML void navigateToUser(ActionEvent event) { loadUI("User.fxml"); }

    private void loadUI(String fxmlFileName) {
        try {

            URL resource = getClass().getResource("/lk/ijse/nadeetradingcompany/view/" + fxmlFileName);

            if (resource == null) {
                new Alert(Alert.AlertType.ERROR, "FXML file not found: " + fxmlFileName).show();
                return;
            }

            contentPane.getChildren().clear();
            Parent node = FXMLLoader.load(resource);

            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);

            contentPane.getChildren().add(node);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Error loading page: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void logout(ActionEvent event) {
        try {
            contentPane.getScene().getWindow().hide();
            URL resource = getClass().getResource("/lk/ijse/nadeetradingcompany/view/Login.fxml");
            Stage stage = new Stage();
            stage.setScene(new Scene(FXMLLoader.load(resource)));
            stage.setTitle("Login - Nadee Trading");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
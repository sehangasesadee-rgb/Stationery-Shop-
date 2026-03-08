package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.nadeetradingcompany.dto.SupplierDTO;
import lk.ijse.nadeetradingcompany.model.SupplierModel;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class SupplierController {
    @FXML private TextField supIdField, supNameField, supContactField, supEmailField;
    @FXML private TableView<SupplierDTO> tableSupplier;
    @FXML private TableColumn<SupplierDTO, String> colSupId, colSupName, colSupContact, colSupEmail;

    private final SupplierModel supplierModel = new SupplierModel();

    public void initialize() {
        colSupId.setCellValueFactory(new PropertyValueFactory<>("supplierId"));
        colSupName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
        colSupContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        colSupEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        supIdField.setEditable(false);
        loadAllSuppliers();
    }

    private boolean isValid() {
        if (!Pattern.matches("[A-Za-z ]+", supNameField.getText())) {
            new Alert(Alert.AlertType.ERROR, "Invalid Name!").show();
            return false;
        }
        if (!Pattern.matches("\\d{10}", supContactField.getText())) {
            new Alert(Alert.AlertType.ERROR, "Invalid Contact Number! (Must be 10 digits)").show();
            return false;
        }
        if (!Pattern.matches("^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$", supEmailField.getText())) {
            new Alert(Alert.AlertType.ERROR, "Invalid Email Address!").show();
            return false;
        }
        return true;
    }

    @FXML void saveSupplier(ActionEvent event) {
        if (isValid()) {
            try {
                SupplierDTO dto = new SupplierDTO(null, supNameField.getText(), supContactField.getText(), supEmailField.getText());
                if (supplierModel.saveSupplier(dto)) {
                    new Alert(Alert.AlertType.INFORMATION, "Supplier Saved!").show();
                    loadAllSuppliers();
                    clearFields(null);
                }
            } catch (Exception e) { new Alert(Alert.AlertType.ERROR, "Save Failed: " + e.getMessage()).show(); }
        }
    }

    @FXML void updateSupplier(ActionEvent event) {
        if (supIdField.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select a Supplier first!").show();
            return;
        }
        if (isValid()) {
            try {
                SupplierDTO dto = new SupplierDTO(supIdField.getText(), supNameField.getText(), supContactField.getText(), supEmailField.getText());
                if (supplierModel.updateSupplier(dto)) {
                    new Alert(Alert.AlertType.INFORMATION, "Supplier Updated!").show();
                    loadAllSuppliers();
                    clearFields(null);
                }
            } catch (Exception e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
        }
    }

    @FXML void deleteSupplier(ActionEvent event) {
        try {
            if (supIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Select a Supplier to delete!").show();
                return;
            }
            if (supplierModel.deleteSupplier(supIdField.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Deleted!").show();
                loadAllSuppliers();
                clearFields(null);
            }
        } catch (Exception e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
    }

    @FXML void onTableClick(MouseEvent event) {
        SupplierDTO selected = tableSupplier.getSelectionModel().getSelectedItem();
        if (selected != null) {
            supIdField.setText(selected.getSupplierId());
            supNameField.setText(selected.getSupplierName());
            supContactField.setText(selected.getContact());
            supEmailField.setText(selected.getEmail());
        }
    }

    @FXML void clearFields(ActionEvent event) {
        supIdField.clear(); supNameField.clear(); supContactField.clear(); supEmailField.clear();
    }

    private void loadAllSuppliers() {
        try {
            ArrayList<SupplierDTO> all = supplierModel.getAllSuppliers();
            tableSupplier.setItems(FXCollections.observableArrayList(all));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
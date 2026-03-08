package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import lk.ijse.nadeetradingcompany.db.DBConnection;
import lk.ijse.nadeetradingcompany.dto.CustomerDTO;
import lk.ijse.nadeetradingcompany.model.CustomerModel;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;
//import net.sf.jasperreports.engine.*;
//import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

public class CustomerController implements Initializable {

    @FXML
    private TextField idField, customerName, customerNumber, customerEmail, userIdField;
    @FXML
    private TableView<CustomerDTO> tableCustomer;
    @FXML
    private TableColumn<CustomerDTO, Integer> colId;
    @FXML
    private TableColumn<CustomerDTO, String> colName, colNumber, colEmail;

//    @FXML
//    private Button btnPrint;
    private final CustomerModel customerModel = new CustomerModel();
    private final ObservableList<CustomerDTO> customerList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) { // load wenna
        colId.setCellValueFactory(new PropertyValueFactory<>("cus_id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colNumber.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadAllCustomers();

        tableCustomer.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) { // auto fill - update , delete
                idField.setText(String.valueOf(newVal.getCus_id()));
                userIdField.setText(String.valueOf(newVal.getUser_id()));
                customerName.setText(newVal.getName());
                customerNumber.setText(newVal.getPhone());
                customerEmail.setText(newVal.getEmail());
            } //model = kriya dto = data store
        });
    }

    @FXML
    void handleSearchCustomer(KeyEvent event) {
        try {
            if (idField.getText().isEmpty()) {
                return;
            }
            CustomerDTO dto = customerModel.searchCustomer(Integer.parseInt(idField.getText()));
            if (dto != null) {
                customerName.setText(dto.getName());
                customerNumber.setText(dto.getPhone());
                customerEmail.setText(dto.getEmail());
                userIdField.setText(String.valueOf(dto.getUser_id()));
            }
        } catch (Exception e) {
        }
    }

    @FXML
    void saveCustomer(ActionEvent event) {
        if (isValid()) {
            try {
                CustomerDTO dto = new CustomerDTO(0, Integer.parseInt(userIdField.getText()), customerName.getText(), customerNumber.getText(), customerEmail.getText());
                if (customerModel.addCustomer(dto)) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer Saved!").show();
                    loadAllCustomers();
                    clearFields();
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Save Failed: Check User ID!").show();
            }
        }
    }

    @FXML
    void handleCustomerUpdate(ActionEvent event) {
        if (idField.getText().isEmpty()) {
            return;
        }
        if (isValid()) {
            try {
                CustomerDTO dto = new CustomerDTO(Integer.parseInt(idField.getText()), Integer.parseInt(userIdField.getText()), customerName.getText(), customerNumber.getText(), customerEmail.getText());
                if (customerModel.updateCustomer(dto)) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer Updated!").show();
                    loadAllCustomers();
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }
        }
    }

    @FXML
    void handleCustomerDelete(ActionEvent event) {
        try {
            if (idField.getText().isEmpty()) {
                return;
            }
            if (customerModel.deleteCustomer(Integer.parseInt(idField.getText()))) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Deleted!").show();
                loadAllCustomers();
                clearFields();
            }
        } catch (Exception e) {
        }
    }

    private boolean isValid() {
        if (!Pattern.matches("^[A-Za-z ]{3,}$", customerName.getText())) {
            return false;
        }
        if (!Pattern.matches("^07[0-9]{8}$", customerNumber.getText())) {
            return false;
        }
        return true;
    }

    private void loadAllCustomers() {
        try {
            customerList.setAll(customerModel.getAllCustomer());
            tableCustomer.setItems(customerList);
        } catch (Exception e) {
        }
    }

    @FXML
    void handleCustomerReset(ActionEvent event) {
        clearFields();
    }

    private void clearFields() {
        idField.clear();
        userIdField.clear();
        customerName.clear();
        customerNumber.clear();
        customerEmail.clear();
    }

    @FXML
    private void handleCustomerPrint(ActionEvent event) {
        try{
            customerModel.printCustomerReports();
        }catch(Exception e){
            e.printStackTrace();
        }
    }


}

package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.nadeetradingcompany.dto.ItemDTO;
import lk.ijse.nadeetradingcompany.model.ItemModel;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ItemController {

    @FXML private TextField itemIdField, itemNameField, priceField, qtyField;
    @FXML private ComboBox<String> cmbCategoryId;
    @FXML private TableView<ItemDTO> tableItem;
    @FXML private TableColumn<ItemDTO, String> colItemId, colItemName, colCategoryId;
    @FXML private TableColumn<ItemDTO, Integer> colQty;
    @FXML private TableColumn<ItemDTO, Double> colPrice;

    private final ItemModel itemModel = new ItemModel();

    public void initialize() {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId")); //pro-
        colItemName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colCategoryId.setCellValueFactory(new PropertyValueFactory<>("categoryId"));

        itemIdField.setEditable(false);
        itemIdField.setPromptText("Auto Generated ID");

        loadCategoryIds();
        loadAllItems();

        tableItem.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) setData(newVal);
        });
    } // select auto fill

    private void setData(ItemDTO item) {
        itemIdField.setText(item.getItemId());
        itemNameField.setText(item.getName());
        priceField.setText(String.valueOf(item.getPrice()));
        qtyField.setText(String.valueOf(item.getQty()));
        cmbCategoryId.setValue(item.getCategoryId());
    }

    private void loadAllItems() {
        try {
            ArrayList<ItemDTO> allItems = itemModel.getAllItems();
            tableItem.setItems(FXCollections.observableArrayList(allItems));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadCategoryIds() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT Category_id FROM Categories");
            cmbCategoryId.getItems().clear();
            while (rst.next()) {
                cmbCategoryId.getItems().add(rst.getString(1));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void saveItem(ActionEvent event) {
        try {

            ItemDTO dto = new ItemDTO(null, itemNameField.getText(),
                    Double.parseDouble(priceField.getText()), Integer.parseInt(qtyField.getText()),
                    cmbCategoryId.getValue());

            if (itemModel.saveItem(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Item Saved Successfully!").show();
                loadAllItems();
                clearFields(null);
            }
        } catch (Exception e) { new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show(); }
    }

    @FXML
    void updateItem(ActionEvent event) {
        try {
            if(itemIdField.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please select an item from the table!").show();
                return;
            }
            ItemDTO dto = new ItemDTO(itemIdField.getText(), itemNameField.getText(),
                    Double.parseDouble(priceField.getText()), Integer.parseInt(qtyField.getText()),
                    cmbCategoryId.getValue());

            if (itemModel.updateItem(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Item Updated!").show();
                loadAllItems();
                clearFields(null);
            }
        } catch (Exception e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
    }

    @FXML
    void deleteItem(ActionEvent event) {
        try {
            if (itemModel.deleteItem(itemIdField.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Item Deleted!").show();
                loadAllItems();
                clearFields(null);
            }
        } catch (Exception e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
    }

    @FXML
    void clearFields(ActionEvent event) {
        itemIdField.clear();
        itemNameField.clear();
        priceField.clear();
        qtyField.clear();
        cmbCategoryId.getSelectionModel().clearSelection();
    }
}
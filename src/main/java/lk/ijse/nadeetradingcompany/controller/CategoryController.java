package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.nadeetradingcompany.dto.CategoryDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;

import java.sql.ResultSet;
import java.util.ArrayList;

public class CategoryController {
    @FXML private TextField txtCategoryId, txtCategoryName;
    @FXML private TableView<CategoryDTO> tblCategory;
    @FXML private TableColumn<CategoryDTO, String> colId, colName;

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("categoryId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("categoryName"));
        loadAllCategories();
    }

    private void loadAllCategories() {
        try {
            ResultSet rst = CrudUtil.execute("SELECT * FROM category");
            ObservableList<CategoryDTO> list = FXCollections.observableArrayList();
            while (rst.next()) {
                list.add(new CategoryDTO(rst.getString(1), rst.getString(2)));
            }
            tblCategory.setItems(list);
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            boolean isSaved = CrudUtil.execute("INSERT INTO category VALUES(?,?)", 
                txtCategoryId.getText(), txtCategoryName.getText());
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Category Saved!").show();
                loadAllCategories();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
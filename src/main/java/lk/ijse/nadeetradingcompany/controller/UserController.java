package lk.ijse.nadeetradingcompany.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.nadeetradingcompany.dto.UserDTO;
import lk.ijse.nadeetradingcompany.model.UserModel;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

public class UserController {
    @FXML private TextField userIdField, usernameField, emailField;
    @FXML private PasswordField passwordField;
    @FXML private TableView<UserDTO> tableUser;
    @FXML private TableColumn<UserDTO, String> colUserId, colUsername, colEmail;

    private final UserModel userModel = new UserModel();

    public void initialize() {
        colUserId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadNextUserId();
        loadAllUsers();

        tableUser.setOnMouseClicked(event -> {
            UserDTO selectedUser = tableUser.getSelectionModel().getSelectedItem();
            if (selectedUser != null) {
                userIdField.setText(selectedUser.getUserId());
                usernameField.setText(selectedUser.getUsername());
                passwordField.setText(selectedUser.getPassword());
                emailField.setText(selectedUser.getEmail());
            }
        });
    }

    private void loadNextUserId() {
        try {
            userIdField.setText(userModel.getNextUserId());
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Error loading next ID").show();
        }
    }

    private void loadAllUsers() {
        try {
            ArrayList<UserDTO> allUsers = userModel.getAllUsers();
            ObservableList<UserDTO> observableList = FXCollections.observableArrayList(allUsers);
            tableUser.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void saveUser(ActionEvent event) {
        String id = userIdField.getText();
        String name = usernameField.getText();
        String password = passwordField.getText();
        String email = emailField.getText();

        if (name.isEmpty() || password.isEmpty() || email.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Fields cannot be empty!").show();
            return;
        }

        // --- Password Validation ---
        if (!password.equals("1234")) {
            new Alert(Alert.AlertType.ERROR, "Invalid Password! Access Denied.").show();
            return;
        }

        try {
            boolean isSaved = userModel.saveUser(new UserDTO(id, name, password, email));
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "User Saved!").show();
                refreshPage(event);
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error!").show();
        }
    }

    @FXML
    void updateUser(ActionEvent event) {
        String id = userIdField.getText();
        String name = usernameField.getText();
        String password = passwordField.getText();
        String email = emailField.getText();

        // --- Password Validation ---
        if (!password.equals("1234")) {
            new Alert(Alert.AlertType.ERROR, "Invalid Password! Update Denied.").show();
            return;
        }

        try {
            boolean isUpdated = userModel.updateUser(new UserDTO(id, name, password, email));
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "User Updated!").show();
                refreshPage(event);
            } else {
                new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error!").show();
        }
    }

    @FXML
    void deleteUser(ActionEvent event) {
        String id = userIdField.getText();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this user?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                boolean isDeleted = userModel.deleteUser(id);
                if (isDeleted) {
                    new Alert(Alert.AlertType.INFORMATION, "User Deleted!").show();
                    refreshPage(event);
                }
            } catch (SQLException e) {
                new Alert(Alert.AlertType.ERROR, "Database Error!").show();
            }
        }
    }

    @FXML
    void clearFields(ActionEvent event) {
        usernameField.clear();
        passwordField.clear();
        emailField.clear();
        loadNextUserId();
    }

    private void refreshPage(ActionEvent event) {
        loadAllUsers();
        clearFields(event);
    }
}
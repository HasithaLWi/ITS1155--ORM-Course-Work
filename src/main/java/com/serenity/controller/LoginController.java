package com.serenity.controller;

import com.serenity.entity.User;
import com.serenity.service.UserService;
import com.serenity.util.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    private final UserService userService = new UserService();

    @FXML
    void handleLogin(ActionEvent event) {
        try {
            User user = userService.login(txtUsername.getText(), txtPassword.getText());
            
            // Route based on role
            if (user.getRole() == User.Role.ADMIN) {
                loadDashboard("/view/DashboardAdmin.fxml", "Admin Dashboard");
            } else if (user.getRole() == User.Role.RECEPTIONIST) {
                loadDashboard("/view/DashboardReceptionist.fxml", "Receptionist Dashboard");
            }

        } catch (Exception e) {
            AlertUtil.showError("Login Failed", e.getMessage());
        }
    }

    private void loadDashboard(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) txtUsername.getScene().getWindow();
            stage.setScene(new Scene(root, 1000, 600));
            stage.setTitle("Serenity Therapy Center - " + title);
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("System Error", "Failed to load dashboard.");
        }
    }
}

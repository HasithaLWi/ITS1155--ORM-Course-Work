package com.serenity.controller;

import com.serenity.dao.GenericDao;
import com.serenity.entity.Therapist;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class DashboardAdminController implements Initializable {

    @FXML
    private TableView<Therapist> tblTherapists;

    @FXML
    private TableColumn<Therapist, Long> colId;

    @FXML
    private TableColumn<Therapist, String> colName;

    @FXML
    private TableColumn<Therapist, String> colEmail;

    @FXML
    private TableColumn<Therapist, String> colPhone;

    @FXML
    private TableColumn<Therapist, String> colSpec;

    private final GenericDao<Therapist> therapistDao = new GenericDao<>(Therapist.class);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTable();
        loadData();
    }

    private void setupTable() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colSpec.setCellValueFactory(new PropertyValueFactory<>("specialization"));
    }

    private void loadData() {
        List<Therapist> therapists = therapistDao.findAll();
        tblTherapists.setItems(FXCollections.observableArrayList(therapists));
    }

    @FXML
    private javafx.scene.control.TextField txtTherapistName;
    @FXML
    private javafx.scene.control.TextField txtTherapistEmail;
    @FXML
    private javafx.scene.control.TextField txtTherapistPhone;
    @FXML
    private javafx.scene.control.TextField txtTherapistSpec;

    @FXML
    void handleAddTherapist(ActionEvent event) {
        try {
            String name = txtTherapistName.getText();
            String email = txtTherapistEmail.getText();
            String phone = txtTherapistPhone.getText();
            String spec = txtTherapistSpec.getText();

            com.serenity.util.ValidationUtil.validateRequired(name, "Name");
            com.serenity.util.ValidationUtil.validateRequired(email, "Email");
            com.serenity.util.ValidationUtil.validateRequired(phone, "Phone");
            com.serenity.util.ValidationUtil.validateEmail(email);
            com.serenity.util.ValidationUtil.validatePhone(phone);

            Therapist therapist = new Therapist();
            therapist.setName(name);
            therapist.setEmail(email);
            therapist.setPhone(phone);
            therapist.setSpecialization(spec);

            therapistDao.save(therapist);
            com.serenity.util.AlertUtil.showInfo("Success", "Therapist added successfully!");
            
            // Clear fields
            txtTherapistName.clear();
            txtTherapistEmail.clear();
            txtTherapistPhone.clear();
            txtTherapistSpec.clear();
            
            loadData();
        } catch (Exception e) {
            com.serenity.util.AlertUtil.showError("Error", e.getMessage());
        }
    }

    @FXML
    void handleLogout(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) tblTherapists.getScene().getWindow();
            stage.setScene(new Scene(root, 600, 500));
            stage.setTitle("Serenity Therapy Center - Login");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

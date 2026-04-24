package com.serenity.controller;

import com.serenity.entity.Patient;
import com.serenity.service.PatientService;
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

public class DashboardReceptionistController implements Initializable {

    @FXML
    private TableView<Patient> tblPatients;

    @FXML
    private TableColumn<Patient, Long> colId;

    @FXML
    private TableColumn<Patient, String> colName;

    @FXML
    private TableColumn<Patient, String> colEmail;

    @FXML
    private TableColumn<Patient, String> colPhone;

    private final PatientService patientService = new PatientService();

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
    }

    private void loadData() {
        List<Patient> patients = patientService.getAllPatients();
        tblPatients.setItems(FXCollections.observableArrayList(patients));
    }

    @FXML
    private javafx.scene.control.TextField txtPatientName;
    @FXML
    private javafx.scene.control.TextField txtPatientEmail;
    @FXML
    private javafx.scene.control.TextField txtPatientPhone;

    @FXML
    void handleAddPatient(ActionEvent event) {
        try {
            Patient patient = new Patient();
            patient.setName(txtPatientName.getText());
            patient.setEmail(txtPatientEmail.getText());
            patient.setPhone(txtPatientPhone.getText());

            patientService.registerPatient(patient);
            
            com.serenity.util.AlertUtil.showInfo("Success", "Patient registered successfully!");
            
            // Clear fields
            txtPatientName.clear();
            txtPatientEmail.clear();
            txtPatientPhone.clear();
            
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
            Stage stage = (Stage) tblPatients.getScene().getWindow();
            stage.setScene(new Scene(root, 600, 500));
            stage.setTitle("Serenity Therapy Center - Login");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

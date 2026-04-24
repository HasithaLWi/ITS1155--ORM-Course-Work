package com.serenity;

import com.serenity.entity.User;
import com.serenity.service.UserService;
import com.serenity.util.HibernateUtil;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Force Hibernate initialization
            HibernateUtil.getSessionFactory();
            
            // Seed Admin User if not exists
            seedData();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 600, 500);
            primaryStage.setTitle("Serenity Therapy Center - Login");
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
            primaryStage.show();
            
            System.out.println("System successfully started!");

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Failed to start application: " + e.getMessage());
        }
    }

    private void seedData() {
        UserService userService = new UserService();
        try {
            userService.registerUser("admin", "admin123", User.Role.ADMIN);
            System.out.println("Admin user seeded successfully.");
        } catch (Exception e) {
            System.out.println("Admin user already exists or seeding failed: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            HibernateUtil.shutdown();
            System.out.println("System shut down successfully.");
        } catch (Throwable e) {
            System.err.println("Shutdown skipped due to initialization failure: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

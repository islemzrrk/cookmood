package org.example.data;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.dao.DatabaseConnection;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        try {
            // ✅ Initialiser la base de données
            DatabaseConnection.getConnection();
            DataSeeder.seed();

            // ✅ Charger le FXML
            FXMLLoader loader = new FXMLLoader(
                    MainApp.class.getResource("/org/example/views/login.fxml")
            );

            Scene scene = new Scene(loader.load(), 900, 620);

            // ✅ Charger le CSS
            scene.getStylesheets().add(
                    MainApp.class.getResource("/css/style.css").toExternalForm()
            );

            stage.setTitle("🍽️ MoodCook");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        // ✅ Fermer proprement la connexion SQLite
        DatabaseConnection.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
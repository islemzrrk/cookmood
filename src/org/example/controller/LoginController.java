package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.model.Session;
import org.example.model.User;
import org.example.service.UserService;

public class LoginController {

    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfAge;
    @FXML private Label lblError;

    private final UserService userService = new UserService();

    @FXML
    public void initialize() {
        lblError.setVisible(false);
    }

    @FXML
    private void onConnexion() {
        String nom    = tfNom.getText().trim();
        String prenom = tfPrenom.getText().trim();
        String ageStr = tfAge.getText().trim();

        // Validation
        if (nom.isEmpty() || prenom.isEmpty() || ageStr.isEmpty()) {
            showError("Veuillez remplir tous les champs.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageStr);
            if (age <= 0 || age > 120) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showError("Âge invalide. Entrez un nombre entre 1 et 120.");
            return;
        }

        // Connexion ou création du compte
        User user = userService.connecterOuCreer(nom, prenom, age);
        Session.getInstance().setCurrentUser(user);

        org.example.controller.SceneManager.switchTo("home.fxml");
    }

    private void showError(String msg) {
        lblError.setText(msg);
        lblError.setVisible(true);
    }
}
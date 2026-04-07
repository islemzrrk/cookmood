package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.example.model.*;
import org.example.service.RecetteService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class HomeController {

    // ====== FXML ======
    @FXML private Label lblBienvenue;
    @FXML private ComboBox<Mood> cbMood;
    @FXML private ComboBox<Weather> cbWeather;
    @FXML private TextField tfIngredients;
    @FXML private VBox resultsBox;
    @FXML private Label lblAucune;

    // ====== Services ======
    private final RecetteService service = new RecetteService();

    // ====== Initialisation ======
    @FXML
    public void initialize() {

        User user = Session.getInstance().getCurrentUser();
        if (user == null) {
            org.example.controller.SceneManager.switchTo("login.fxml");
            return;
        }

        lblBienvenue.setText("Bonjour " + user.getPrenom() + " 👋");

        cbMood.getItems().setAll(Mood.values());
        cbWeather.getItems().setAll(Weather.values());

        cbMood.setPromptText("Choisir votre humeur");
        cbWeather.setPromptText("Choisir la météo");

        lblAucune.setVisible(false);
    }

    // ====== Recherche ======
    @FXML
    private void onRechercher() {

        Mood mood = cbMood.getValue();
        Weather weather = cbWeather.getValue();

        if (mood == null || weather == null) {
            afficherMessage("Veuillez sélectionner une humeur et la météo.");
            return;
        }

        List<String> ingredients = parseIngredients(tfIngredients.getText());

        User user = Session.getInstance().getCurrentUser();
        if (user == null) {
            org.example.controller.SceneManager.switchTo("login.fxml");
            return;
        }

        List<Recette> recettes =
                service.recommander(mood, weather, ingredients, user.getAge());

        resultsBox.getChildren().clear();
        lblAucune.setVisible(false);

        if (recettes.isEmpty()) {
            afficherMessage("Aucune recette trouvée pour cette combinaison.");
            return;
        }

        recettes.forEach(r ->
                resultsBox.getChildren().add(buildCard(r, ingredients))
        );
    }

    // ====== Carte Recette ======
    private VBox buildCard(Recette r, List<String> userIngredients) {

        VBox card = new VBox(5);
        card.getStyleClass().add("recette-card");

        Label titre = new Label("🍽️ " + r.getName());
        titre.getStyleClass().add("card-title");

        Label type = new Label(
                "Type : " + r.getType() + (r.isAlcool() ? " 🍷 Alcool" : "")
        );
        type.getStyleClass().add("card-meta");

        Label ingredients = new Label("Ingrédients : " + r.getIngredientsRaw());
        ingredients.setWrapText(true);

        Label instructions = new Label("Instructions : " + r.getInstructions());
        instructions.setWrapText(true);
        instructions.getStyleClass().add("card-instructions");

        card.getChildren().addAll(titre, type, ingredients, instructions);

        if (!userIngredients.isEmpty()) {
            int score = service.calculerScore(r, userIngredients);
            Label scoreLabel =
                    new Label("Score de correspondance : " + score + " ingrédient(s)");
            scoreLabel.getStyleClass().add("card-score");
            card.getChildren().add(scoreLabel);
        }

        return card;
    }

    // ====== Navigation ======
    @FXML
    private void onGoRecettes() {
        org.example.controller.SceneManager.switchTo("recettes.fxml");
    }

    @FXML
    private void onGoFavoris() {
        org.example.controller.SceneManager.switchTo("favoris.fxml");
    }

    @FXML
    private void onDeconnexion() {
        Session.getInstance().logout();
        org.example.controller.SceneManager.switchTo("login.fxml");
    }

    // ====== Utilitaires ======
    private void afficherMessage(String msg) {
        lblAucune.setText(msg);
        lblAucune.setVisible(true);
    }

    private List<String> parseIngredients(String input) {
        if (input == null || input.trim().isEmpty()) {
            return List.of();
        }

        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.*;
import org.example.service.FavorisService;
import org.example.service.RecetteService;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class RecetteController {

    // ── TableView ──
    @FXML private TableView<Recette> tableRecettes;
    @FXML private TableColumn<Recette, Integer> colId;
    @FXML private TableColumn<Recette, String>  colNom;
    @FXML private TableColumn<Recette, Mood>    colMood;
    @FXML private TableColumn<Recette, Weather> colWeather;
    @FXML private TableColumn<Recette, String>  colType;
    @FXML private TableColumn<Recette, Boolean> colAlcool;

    // ── Formulaire ──
    @FXML private TextField     tfNom;
    @FXML private ComboBox<Mood>    cbMood;
    @FXML private ComboBox<Weather> cbWeather;
    @FXML private TextField     tfIngredients;
    @FXML private TextArea      taInstructions;
    @FXML private ComboBox<String>  cbType;
    @FXML private CheckBox      chkAlcool;
    @FXML private Label         lblStatus;

    // ── Recherche ──
    @FXML private TextField tfSearch;

    private final RecetteService   recetteService = new RecetteService();
    private final FavorisService   favorisService = new FavorisService();
    private ObservableList<Recette> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Colonnes
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("name"));
        colMood.setCellValueFactory(new PropertyValueFactory<>("mood"));
        colWeather.setCellValueFactory(new PropertyValueFactory<>("weather"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colAlcool.setCellValueFactory(new PropertyValueFactory<>("alcool"));

        colAlcool.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : (item ? "Oui 🍷" : "Non"));
            }
        });

        // ComboBoxes formulaire
        cbMood.getItems().addAll(Mood.values());
        cbWeather.getItems().addAll(Weather.values());
        cbType.getItems().addAll("meal", "snack");

        // Charger les données
        loadData();

        // Clic sur ligne → remplir formulaire
        tableRecettes.getSelectionModel().selectedItemProperty().addListener(
                (obs, old, selected) -> { if (selected != null) fillForm(selected); });

        // Recherche en temps réel
        tfSearch.textProperty().addListener((obs, old, q) -> doSearch(q));

        lblStatus.setText("");
    }

    // ─── Charger ──────────────────────────────────────────────────────────────

    private void loadData() {
        data.setAll(recetteService.toutesLesRecettes());
        tableRecettes.setItems(data);
    }

    // ─── Recherche ────────────────────────────────────────────────────────────

    private void doSearch(String q) {
        if (q == null || q.isBlank()) {
            loadData();
        } else {
            data.setAll(recetteService.rechercher(q.trim()));
            tableRecettes.setItems(data);
        }
    }

    // ─── Remplir le formulaire depuis la sélection ────────────────────────────

    private void fillForm(Recette r) {
        tfNom.setText(r.getName());
        cbMood.setValue(r.getMood());
        cbWeather.setValue(r.getWeather());
        tfIngredients.setText(r.getIngredientsRaw());
        taInstructions.setText(r.getInstructions());
        cbType.setValue(r.getType());
        chkAlcool.setSelected(r.isAlcool());
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────

    @FXML
    private void onAjouter() {
        Recette r = buildFromForm();
        if (r == null) return;

        if (recetteService.ajouterRecette(r)) {
            loadData();
            clearForm();
            setStatus("✅ Recette ajoutée avec succès !");
        } else {
            setStatus("❌ Erreur lors de l'ajout.");
        }
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────

    @FXML
    private void onModifier() {
        Recette selected = tableRecettes.getSelectionModel().getSelectedItem();
        if (selected == null) { setStatus("⚠️ Sélectionnez une recette à modifier."); return; }

        Recette r = buildFromForm();
        if (r == null) return;
        r.setId(selected.getId());

        if (recetteService.modifierRecette(r)) {
            loadData();
            clearForm();
            setStatus("✅ Recette modifiée avec succès !");
        } else {
            setStatus("❌ Erreur lors de la modification.");
        }
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────

    @FXML
    private void onSupprimer() {
        Recette selected = tableRecettes.getSelectionModel().getSelectedItem();
        if (selected == null) { setStatus("⚠️ Sélectionnez une recette à supprimer."); return; }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmer la suppression");
        confirm.setHeaderText("Supprimer « " + selected.getName() + " » ?");
        confirm.setContentText("Cette action est irréversible.");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            if (recetteService.supprimerRecette(selected.getId())) {
                loadData();
                clearForm();
                setStatus("✅ Recette supprimée.");
            } else {
                setStatus("❌ Erreur lors de la suppression.");
            }
        }
    }

    // ─── Ajouter aux favoris ──────────────────────────────────────────────────

    @FXML
    private void onAjouterFavori() {
        Recette selected = tableRecettes.getSelectionModel().getSelectedItem();
        if (selected == null) { setStatus("⚠️ Sélectionnez une recette."); return; }

        User user = Session.getInstance().getCurrentUser();
        if (favorisService.estFavori(user.getId(), selected.getId())) {
            setStatus("⭐ Déjà dans vos favoris !");
        } else if (favorisService.ajouter(user.getId(), selected.getId())) {
            setStatus("⭐ Ajouté aux favoris !");
        } else {
            setStatus("❌ Erreur.");
        }
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private Recette buildFromForm() {
        String nom    = tfNom.getText().trim();
        Mood mood     = cbMood.getValue();
        Weather weath = cbWeather.getValue();
        String ingStr = tfIngredients.getText().trim();
        String instr  = taInstructions.getText().trim();
        String type   = cbType.getValue();

        if (nom.isEmpty() || mood == null || weath == null || ingStr.isEmpty()
                || instr.isEmpty() || type == null) {
            setStatus("⚠️ Veuillez remplir tous les champs.");
            return null;
        }

        List<String> ings = Arrays.asList(ingStr.split(","));
        return new Recette(nom, mood, weath, ings, instr, type, chkAlcool.isSelected());
    }

    private void clearForm() {
        tfNom.clear(); cbMood.setValue(null); cbWeather.setValue(null);
        tfIngredients.clear(); taInstructions.clear();
        cbType.setValue(null); chkAlcool.setSelected(false);
        tableRecettes.getSelectionModel().clearSelection();
    }

    private void setStatus(String msg) { lblStatus.setText(msg); }

    // ─── Navigation ───────────────────────────────────────────────────────────

    @FXML private void onGoHome()     { org.example.controller.SceneManager.switchTo("home.fxml"); }
    @FXML private void onGoFavoris()  { org.example.controller.SceneManager.switchTo("favoris.fxml"); }
    @FXML private void onDeconnexion() {
        Session.getInstance().logout();
        org.example.controller.SceneManager.switchTo("login.fxml");
    }
}
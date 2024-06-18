package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.vue.IHM;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Controleur implements Initializable {
    // Déclarations des éléments de la vue
    @FXML
    ComboBox<String> comboBoxSurface;

    @FXML
    Button btnAddSpeciale;

    @FXML
    TextField textFieldNomRallye;

    @FXML
    TextField textFieldDateDebutRallye;

    @FXML
    TextField textFieldDateFinRallye;

    @FXML
    TextField textFieldNomSpeciale;

    @FXML
    TextField textFieldHeureSpeciale;

    @FXML
    TextField textFieldDistanceSpeciale;

    @FXML
    TextField textFieldDeniveleSpeciale;

    @FXML
    TextField textFieldLieuDepartSpeciale;

    @FXML
    TextField textFieldLieuArriveSpeciale;

    @FXML
    Button btnAjoutActeurSpeciale;

    @FXML
    Button btnAjoutEcurie;

    @FXML
    Button btnCreerRallye;

    @FXML
    Button btnEnregistrerRallye;

    @FXML
    ComboBox<String> comboBoxPosteActeur;

    @FXML
    public void onAddSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'une spéciale");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @FXML
    public void onAddActeurEcurieButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurEcurie.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'un acteur");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        comboBoxSurface.getItems().removeAll(comboBoxSurface.getItems());
        comboBoxSurface.getItems().addAll("Asphalte", "Terre", "Sable", "Neige", "Sable", "Gravier");

        comboBoxPosteActeur.getItems().removeAll(comboBoxSurface.getItems());
        comboBoxPosteActeur.getItems().addAll("Pilote", "Copilote", "Mécanicien", "Commissaire de course", "Sécurité", "Personnel soignant");
    }

    public void saisirUtilisateur() {
    }

    public void creerUtilisateur(IHM.InfosUtilisateur data) {
    }

    public void saisirEvenement() {
    }

    public void creerEvenement(IHM.InfosNouvelEvenement infos) {
    }
}
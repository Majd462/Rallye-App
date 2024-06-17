package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.vue.IHM;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Controleur {

    @FXML
    Button btnAddSpeciale;

    @FXML
    public void onAddSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ajoutSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'une spéciale");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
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
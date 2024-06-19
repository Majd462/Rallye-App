package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;
import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;
import fr.uga.iut2.genevent.util.languages.Fr;
import fr.uga.iut2.genevent.vue.IHM;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

    // Déclarations des éléments de la vue Rallye
    @FXML
    TextField textFieldNomRallye;

    @FXML
    TextField textFieldDateDebutRallye;

    @FXML
    TextField textFieldDateFinRallye;

    @FXML
    Button btnAddSpeciale;

    @FXML
    VBox listeSpecialeRallye;

    @FXML
    VBox vboxHistoriqueRallye;

    @FXML
    Button btnCreerRallye;

    @FXML
    Button btnEnregistrerRallye;



    // declarations éléments de la vue Spéciale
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
    ComboBox<String> comboBoxSurface;

    @FXML
    Button btnAjouterActeurSpeciale;

    @FXML
    Button btnAjoutEcurie;

    @FXML
    VBox listeActeurSpeciale;

    @FXML
    VBox listeEcurieSpeciale;

    @FXML
    Button btnEnregistrerSpeciale;

    @FXML
    Button btnCreerSpeciale;

    @FXML
    VBox vboxHistoriqueSpeciale;



    //declarations éléments de la vue Ecurie
    @FXML
    TextField texteFieldNomEcurie;

    @FXML
    Button btnAjouterVoiture;

    @FXML
    Button btnAjouterActeurEcurie;

    @FXML
    VBox listeVoitureEcurie;

    @FXML
    VBox ListeActeurEcurie;

    @FXML
    Button btnEnregistrerEcurie;

    @FXML
    Button btnCreerEcurie;

    @FXML
    VBox vboxHistoriqueEcurie;



    //Déclaration éléments de la vue Voiture
    @FXML
    TextField textFieldNumVoiture;

    @FXML
    TextField textFieldNomVoiture;

    @FXML
    Button btnFicheTechnique;

    @FXML
    Button btnAjouterPiloteCopilote;

    @FXML
    ScrollPane afficheFicheTechnique;

    @FXML
    VBox vboxListePiloteVoiture;

    @FXML
    Button btnEnregistrerVoiture;

    @FXML
    Button btnCreerVoiture;

    @FXML
    VBox vboxHistoriqueVoiture;



    //déclarations des éléments de la vue Acteur
    @FXML
    TextField textFieldNumLicenceActeur;

    @FXML
    TextField TextFieldNomActeur;

    @FXML
    TextField TextFieldPrenomActeur;

    @FXML
    ComboBox<String> comboBoxPosteActeur;

    @FXML
    TextField TextFieldTelephoneActeur;

    @FXML
    TextField TextFieldEmailActeur;

    @FXML
    TextField TextFieldNaissanceActeur;

    @FXML
    Button btnEnregistrerActeur;

    @FXML
    Button btnCreerActeur;

    @FXML
    VBox vboxHistoriqueActeur;



    //Déclarations éléments de la vue Fiche Technique
    @FXML
    TextField textFieldPoids;

    @FXML
    TextField textFieldNbChevaux;

    @FXML
    TextField textFieldNbCouple;

    @FXML
    TextField textFieldNbCylindre;

    @FXML
    RadioButton btnRadioTurboOui;

    @FXML
    RadioButton btnRadioTurboNon;

    @FXML
    TextField TextFieldCylindree;

    @FXML
    ComboBox<String> comboboxMotricite;

    @FXML
    ComboBox<String> comboboxRefroidissement;

    @FXML
    Button btnAnnulerFicheTechnique;

    @FXML
    Button btnEnregistrerFicheTechnique;



    //Déclarations des éléments de la vue ajout Spéciale
    @FXML
    ComboBox<String> comboboxSelectionnerSpeciale;

    @FXML
    Button btnAjoutSpeciale;



    //Déclarations des éléments de la vue ajout Voiture
    @FXML
    ComboBox<String> comboboxSelectionnerVoiture;

    @FXML
    Button btnAjoutVoiture;

    //Déclarations des éléments de la vur ajout Acteur (dans Ecurie)
    @FXML
    ComboBox<String> comboBoxSelectionActeurEcurie;

    @FXML
    Button btnAjoutActeurEcurie;



    //Déclarations des éléments de la vue ajout Acteur (dans Spéciale)
    @FXML
    ComboBox<String> comboboxSelectionnerActeurSpeciale;

    @FXML
    Button btnAjoutActeurSpeciale;


    //Déclarations des éléments de la vue ajoutActeur (dans Voiture)
    @FXML
    ComboBox<String> comboboxSelectionnerActeurVoiture;

    @FXML
    Button btnAjoutActeurVoiture;



    //Déclarations des éléments de la vue ajoutEcurie
    @FXML
    ComboBox<String> comboboxSelectionnerEcurie;

    @FXML
    Button btnAjoutEcurieSpeciale;




    @FXML
    public void onAddSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle(Fr.CHOIX_SPECIALE.getText());

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @FXML
    public void onAddActeurEcurieButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurEcurie.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle(Fr.CHOIX_ACTEUR.getText());

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        comboBoxSurface.getItems().removeAll(comboBoxSurface.getItems());

        // Initialisation des différentes types de surface dans la comboBoxSurface
        comboBoxSurface.getItems().addAll(
                EnumTypeSurface.Asphalte.getText(),
                EnumTypeSurface.Terre.getText(),
                EnumTypeSurface.Sable.getText(),
                EnumTypeSurface.Neige.getText(),
                EnumTypeSurface.Glace.getText(),
                EnumTypeSurface.Gravier.getText()
        );


        comboBoxPosteActeur.getItems().removeAll(comboBoxSurface.getItems());

        // Initialisation des différents postes dans la comboBoxPosteActeur
        comboBoxPosteActeur.getItems().addAll(
                EnumPoste.Pilote.getText(),
                EnumPoste.Copilote.getText(),
                EnumPoste.Mecanicien.getText(),
                EnumPoste.Commissaire_de_Course.getText(),
                EnumPoste.Securite.getText(),
                EnumPoste.Personnel_Soignant.getText()
        );
    }

    public void saisirUtilisateur() {
    }

    public void creerUtilisateur(IHM.InfosUtilisateur data) {
    }

    public void saisirEvenement() {
    }

    public void creerEvenement(IHM.InfosNouvelEvenement infos) {
    }


    //PARTIE CONCERNANT LA CREATION DE VOITURE
    @FXML
    public void creationVoiture() {
        String voitureNom = textFieldNomVoiture.getText();
        
    }
}
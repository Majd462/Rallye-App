package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.*;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumRefroidissement;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;
import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;
import fr.uga.iut2.genevent.modele.Exception.*;
import fr.uga.iut2.genevent.util.languages.Fr;
import fr.uga.iut2.genevent.vue.IHM;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface.parseTypeSurface;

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


    // declarations éléments de la vue Ecurie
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
    TextField textFieldNomActeur;

    @FXML
    TextField textFieldPrenomActeur;

    @FXML
    ComboBox<String> comboBoxPosteActeur;

    @FXML
    TextField textFieldTelephoneActeur;

    @FXML
    TextField textFieldEmailActeur;

    @FXML
    TextField textFieldNaissanceActeur;

    @FXML
    Button btnEnregistrerActeur;

    @FXML
    Button btnCreerActeur;

    @FXML
    VBox vboxHistoriqueActeur;

    @FXML
    Label labelLicenceActeur;

    @FXML
    HBox hboxCreerButton;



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

    // Déclarations des éléments de la vur ajout Acteur (dans Ecurie)
    @FXML
    ComboBox<String> comboBoxSelectionActeurEcurie;

    @FXML
    Button btnAjoutActeurEcurie;



    //Déclarations des éléments de la vue ajout Acteur (dans Spéciale)
    @FXML
    ComboBox<String> comboboxSelectionnerActeurSpeciale;

    @FXML
    Button btnAjoutActeurSpeciale;

    // Déclarations des éléments de la vue ajoutActeur (dans Voiture)
    @FXML
    ComboBox<String> comboboxSelectionnerActeurVoiture;

    @FXML
    Button btnAjoutActeurVoiture;


    //Déclarations des éléments de la vue ajoutEcurie
    @FXML
    ComboBox<String> comboboxSelectionnerEcurie;

    @FXML
    Button btnAjoutEcurieSpeciale;


    ArrayList<Acteur> acteursCrees = new ArrayList<>();
    ArrayList<Voiture> voituresCrees = new ArrayList<>();
    ArrayList<Ecurie> ecuriesCrees = new ArrayList<>();
    ArrayList<Speciale> specialesCrees = new ArrayList<>();


    @FXML
    public void onAddSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle(Fr.CHOIX_SPECIALE.getText());

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        // Initialiser la combobox avec les acteurs appropriés
        for (int i = 0; i < specialesCrees.size(); i++) {
            comboboxSelectionnerSpeciale.getItems().addAll(specialesCrees.get(i).getNom() + " " + " id : " + acteursCrees.get(i).getIdActeur());
        }

    }


    private HashSet<Speciale> specialesRallye = new HashSet<>();

    public void onAjoutSpecialeRallye() {
        String valeurCombobox = comboboxSelectionnerSpeciale.getValue();
        if (valeurCombobox == null) {
            System.err.println("Erreur : aucune spéciale sélectionnée.");
            return;
        }

        UUID idSpeciale = extractUUID(valeurCombobox);
        System.out.println("UUID extrait : " + idSpeciale);

        GridPane specialeElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible
        specialeElement.getColumnConstraints().addAll(col1, col2);

        specialeElement.setAlignment(Pos.TOP_CENTER);
        specialeElement.setStyle("-fx-border-color: black;");
        specialeElement.getStyleClass().add("historiqueElement");
        specialeElement.setPadding(new Insets(5));

        Speciale specialeAAjouter = null;

        // Rechercher la spéciale correspondante dans la liste des spéciales créées
        for (Speciale speciale : specialesCrees) {
            System.out.println("Vérification de la spéciale: " + speciale.getIdSpeciale());
            if (speciale.getIdSpeciale().compareTo(idSpeciale) == 0) {
                specialeAAjouter = speciale;
                break;
            }
        }

        if (specialeAAjouter != null) {
            specialesRallye.add(specialeAAjouter); // Ajouter la spéciale à la liste des spéciales du rallye

            Label labelNom = new Label(specialeAAjouter.getNom());
            labelNom.setAlignment(Pos.CENTER);
            labelNom.setPadding(new Insets(5));

            Label labelHeureDebut = new Label("Heure de début: " + specialeAAjouter.getHeureDebut().toString());
            labelHeureDebut.setAlignment(Pos.CENTER);
            labelHeureDebut.setPadding(new Insets(5));

            Label labelDistance = new Label("Distance: " + specialeAAjouter.getDistance() + " km");
            labelDistance.setAlignment(Pos.CENTER);
            labelDistance.setPadding(new Insets(5));

            Label labelDenivele = new Label("Dénivelé: " + specialeAAjouter.getDenivele() + " m");
            labelDenivele.setAlignment(Pos.CENTER);
            labelDenivele.setPadding(new Insets(5));

            Label labelLieuDepart = new Label("Lieu de départ: " + specialeAAjouter.getLieuDepart());
            labelLieuDepart.setAlignment(Pos.CENTER);
            labelLieuDepart.setPadding(new Insets(5));

            Label labelLieuArrive = new Label("Lieu d'arrivée: " + specialeAAjouter.getLieuArrive());
            labelLieuArrive.setAlignment(Pos.CENTER);
            labelLieuArrive.setPadding(new Insets(5));

            Label labelTypeSurface = new Label("Type de surface: " + specialeAAjouter.getTypeSurface().getText());
            labelTypeSurface.setAlignment(Pos.CENTER);
            labelTypeSurface.setPadding(new Insets(5));

            specialeElement.setHalignment(labelNom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            specialeElement.setHalignment(labelHeureDebut, HPos.CENTER);
            specialeElement.setHalignment(labelDistance, HPos.CENTER);
            specialeElement.setHalignment(labelDenivele, HPos.CENTER);
            specialeElement.setHalignment(labelLieuDepart, HPos.CENTER);
            specialeElement.setHalignment(labelLieuArrive, HPos.CENTER);
            specialeElement.setHalignment(labelTypeSurface, HPos.CENTER);

            specialeElement.setValignment(labelNom, VPos.CENTER); // Centrer verticalement le Label dans la cellule
            specialeElement.setValignment(labelHeureDebut, VPos.CENTER);
            specialeElement.setValignment(labelDistance, VPos.CENTER);
            specialeElement.setValignment(labelDenivele, VPos.CENTER);
            specialeElement.setValignment(labelLieuDepart, VPos.CENTER);
            specialeElement.setValignment(labelLieuArrive, VPos.CENTER);
            specialeElement.setValignment(labelTypeSurface, VPos.CENTER);

            specialeElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
            specialeElement.add(labelHeureDebut, 1, 0); // Colonne 1, Ligne 0
            specialeElement.add(labelDistance, 0, 1); // Colonne 0, Ligne 1
            specialeElement.add(labelDenivele, 1, 1); // Colonne 1, Ligne 1
            specialeElement.add(labelLieuDepart, 0, 2); // Colonne 0, Ligne 2
            specialeElement.add(labelLieuArrive, 1, 2); // Colonne 1, Ligne 2
            specialeElement.add(labelTypeSurface, 0, 3); // Colonne 0, Ligne 3

            listeSpecialeRallye.getChildren().add(specialeElement);
        } else {
            System.err.println("Erreur : spéciale non trouvée.");
        }

        // Fermer la fenêtre de sélection de spéciale
        Stage stage = (Stage) btnAjoutSpeciale.getScene().getWindow();
        stage.close();
    }





    private List<Acteur> acteursSpeciales = new ArrayList<>();
    public void onCreerSpecialeButton() throws IOException {
        String nomSpeciale = textFieldNomSpeciale.getText();
        String heureDebut = textFieldHeureSpeciale.getText();
        String distance = textFieldDistanceSpeciale.getText();
        String denivele = textFieldDeniveleSpeciale.getText();
        String lieuDepart = textFieldLieuDepartSpeciale.getText();
        String lieuArrive = textFieldLieuArriveSpeciale.getText();
        String typeSurfaceStr = comboBoxSurface.getValue();

        if (nomSpeciale == null || nomSpeciale.trim().isEmpty()) {
            throw new IOException("Le nom de la spéciale ne doit pas être vide.");
        }

        if (heureDebut == null || heureDebut.trim().isEmpty()) {
            throw new IOException("L'heure de début ne doit pas être vide.");
        }

        if (distance == null || distance.trim().isEmpty()) {
            throw new IOException("La distance ne doit pas être vide.");
        }

        if (denivele == null || denivele.trim().isEmpty()) {
            throw new IOException("Le dénivelé ne doit pas être vide.");
        }

        if (lieuDepart == null || lieuDepart.trim().isEmpty()) {
            throw new IOException("Le lieu de départ ne doit pas être vide.");
        }

        if (lieuArrive == null || lieuArrive.trim().isEmpty()) {
            throw new IOException("Le lieu d'arrivée ne doit pas être vide.");
        }

        if (typeSurfaceStr == null || typeSurfaceStr.trim().isEmpty()) {
            throw new IOException("Le type de surface ne doit pas être vide.");
        }

        // Utiliser la méthode parseTypeSurface pour convertir le type de surface
        EnumTypeSurface typeSurface = parseTypeSurface(typeSurfaceStr);


        // Création de l'écurie spéciale avec les détails et les acteurs
        Speciale speciale = new Speciale(
                nomSpeciale,
                LocalTime.parse(heureDebut),
                Integer.parseInt(distance),
                Integer.parseInt(denivele),
                lieuDepart,
                lieuArrive,
                typeSurface,
                ecuriesSpeciales,
                new HashSet<>(acteursSpeciales)
        );

        // Ajouter l'écurie spéciale à la liste des écuries spéciales créées
        specialesCrees.add(speciale);

        // Mettre à jour l'interface utilisateur
        GridPane specialeElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        specialeElement.getColumnConstraints().addAll(col1, col2);

        specialeElement.setAlignment(Pos.TOP_CENTER);
        specialeElement.setStyle("-fx-border-color: black;");
        specialeElement.setPadding(new Insets(5));

        Label labelNomSpeciale = new Label("Nom: " + nomSpeciale);
        labelNomSpeciale.setAlignment(Pos.CENTER);
        labelNomSpeciale.setPadding(new Insets(5));

        Label labelHeureDebut = new Label("Heure de début: " + heureDebut);
        labelHeureDebut.setAlignment(Pos.CENTER);
        labelHeureDebut.setPadding(new Insets(5));

        Label labelDistance = new Label("Distance: " + distance + " km");
        labelDistance.setAlignment(Pos.CENTER);
        labelDistance.setPadding(new Insets(5));

        Label labelDenivele = new Label("Dénivelé: " + denivele + " m");
        labelDenivele.setAlignment(Pos.CENTER);
        labelDenivele.setPadding(new Insets(5));

        Label labelLieuDepart = new Label("Lieu de départ: " + lieuDepart);
        labelLieuDepart.setAlignment(Pos.CENTER);
        labelLieuDepart.setPadding(new Insets(5));

        Label labelLieuArrive = new Label("Lieu d'arrivée: " + lieuArrive);
        labelLieuArrive.setAlignment(Pos.CENTER);
        labelLieuArrive.setPadding(new Insets(5));

        Label labelTypeSurface = new Label("Type de surface: " + typeSurface.getText());
        labelTypeSurface.setAlignment(Pos.CENTER);
        labelTypeSurface.setPadding(new Insets(5));

        // Créer une chaîne de caractères pour les acteurs
        StringBuilder acteursString = new StringBuilder();
        for (Acteur acteur : acteursSpeciales) {
            acteursString.append(acteur.getNom()).append(" ").append(acteur.getPrenom()).append(" (").append(acteur.getPoste()).append(")\n");
        }

        Label labelActeurs = new Label("Acteurs:\n" + acteursString.toString());
        labelActeurs.setAlignment(Pos.CENTER);
        labelActeurs.setPadding(new Insets(5));

        // Ajout des labels au GridPane
        specialeElement.add(labelNomSpeciale, 0, 0); // Colonne 0, Ligne 0
        specialeElement.add(labelHeureDebut, 1, 0); // Colonne 1, Ligne 0
        specialeElement.add(labelDistance, 0, 1); // Colonne 0, Ligne 1
        specialeElement.add(labelDenivele, 1, 1); // Colonne 1, Ligne 1
        specialeElement.add(labelLieuDepart, 0, 2); // Colonne 0, Ligne 2
        specialeElement.add(labelLieuArrive, 1, 2); // Colonne 1, Ligne 2
        specialeElement.add(labelTypeSurface, 0, 3); // Colonne 0, Ligne 3
        specialeElement.add(labelActeurs, 1, 3); // Colonne 1, Ligne 3

        // Ajouter le GridPane au conteneur principal (par exemple un VBox ou un ScrollPane)
        vboxHistoriqueSpeciale.getChildren().add(specialeElement);

        // Réinitialiser les champs de texte et les sélections après l'ajout de l'écurie spéciale
        textFieldNomSpeciale.setText("");
        textFieldHeureSpeciale.setText("");
        textFieldDistanceSpeciale.setText("");
        textFieldDeniveleSpeciale.setText("");
        textFieldLieuDepartSpeciale.setText("");
        textFieldLieuArriveSpeciale.setText("");
        comboBoxSurface.setValue(null);
        acteursSpeciales.clear(); // Réinitialiser la liste des acteurs pour la prochaine écurie spéciale

        // Supprimer les affichages des acteurs ajoutés
        listeEcurieSpeciale.getChildren().clear();
        listeActeurSpeciale.getChildren().clear();
    }

    @FXML
    public void onAddEcurieSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutEcurieSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'une écurie");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        for (Ecurie ecurie : ecuriesCrees) {
            comboboxSelectionnerEcurie.getItems().add(ecurie.getNom() + " " + ecurie.getNom() + " id : " + ecurie.getIdEcurie());
        }
    }

    private HashSet<Ecurie> ecuriesSpeciales = new HashSet<>();
    public void onAjoutEcurieSpeciale() {
        String valeurCombobox = comboboxSelectionnerEcurie.getValue();
        UUID idEcurie = extractUUID(valeurCombobox);

        GridPane ecurieElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible
        ecurieElement.getColumnConstraints().addAll(col1, col2);

        ecurieElement.setAlignment(Pos.TOP_CENTER);
        ecurieElement.setStyle("-fx-border-color: black;");
        ecurieElement.getStyleClass().add("historiqueElement");
        ecurieElement.setPadding(new Insets(5));

        Ecurie ecurieAAjouter = null;

        // Rechercher l'écurie correspondante dans la liste des écuries créées
        for (Ecurie ecurie : ecuriesCrees) {
            if (ecurie.getIdEcurie().equals(idEcurie)) {
                ecurieAAjouter = ecurie;
                break;
            }
        }

        if (ecurieAAjouter != null) {
            ecuriesSpeciales.add(ecurieAAjouter); // Ajouter l'écurie à la liste des écuries spéciales

            Label labelNom = new Label(ecurieAAjouter.getNom());
            labelNom.setAlignment(Pos.CENTER);
            labelNom.setPadding(new Insets(5));

            // Créer une chaîne de caractères pour afficher la liste des voitures de l'écurie
            StringBuilder voituresString = new StringBuilder("Voitures : ");
            List<Voiture> voitures = new ArrayList<>(ecurieAAjouter.getVoitures());
            for (int i = 0; i < voitures.size(); i++) {
                Voiture voiture = voitures.get(i);
                voituresString.append(voiture.getNom());
                if (i < voitures.size() - 1) {
                    voituresString.append(", ");
                }
            }

            Label labelVoitures = new Label(voituresString.toString());
            labelVoitures.setAlignment(Pos.CENTER);
            labelVoitures.setPadding(new Insets(5));

            ecurieElement.setHalignment(labelNom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            ecurieElement.setHalignment(labelVoitures, HPos.CENTER); // Centrer horizontalement le Label dans la cellule

            ecurieElement.setValignment(labelNom, VPos.CENTER); // Centrer verticalement le Label dans la cellule
            ecurieElement.setValignment(labelVoitures, VPos.CENTER); // Centrer verticalement le Label dans la cellule

            ecurieElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
            ecurieElement.add(labelVoitures, 1, 0); // Colonne 1, Ligne 0

            listeEcurieSpeciale.getChildren().add(ecurieElement);
        }

        // Fermer la fenêtre de sélection d'écurie spéciale
        Stage stage = (Stage) btnAjoutEcurieSpeciale.getScene().getWindow();
        stage.close();
    }


    @FXML
    public void onAddActeurSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'un acteur");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        // Initialiser la combobox avec les acteurs appropriés
        for (int i = 0; i < acteursCrees.size(); i++) {
            comboboxSelectionnerActeurSpeciale.getItems().addAll(acteursCrees.get(i).getNom() + " " + acteursCrees.get(i).getPrenom() + " id : " + acteursCrees.get(i).getIdActeur());
        }
    }

    public void onAjoutActeurSpeciale() {
        String valeurCombobox = comboboxSelectionnerActeurSpeciale.getValue();
        UUID idActeur = extractUUID(valeurCombobox);

        GridPane acteurElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        acteurElement.getColumnConstraints().addAll(col1, col2);

        acteurElement.setAlignment(Pos.TOP_CENTER);
        acteurElement.setStyle("-fx-border-color: black;");
        acteurElement.getStyleClass().add("historiqueElement");
        acteurElement.setPadding(new Insets(5));

        Acteur acteurAAjouter = null;

        for (Acteur acteur : acteursCrees) {
            if (acteur.getIdActeur().compareTo(idActeur) == 0) {
                acteurAAjouter = acteur;
                break;
            }
        }

        if (acteurAAjouter != null) {
            acteursSpeciales.add(acteurAAjouter); // Ajouter l'acteur à la liste des acteurs spéciaux

            Label labelNom = new Label(acteurAAjouter.getNom());
            labelNom.setAlignment(Pos.CENTER);
            labelNom.setPadding(new Insets(5));

            Label labelPrenom = new Label(acteurAAjouter.getPrenom());
            labelPrenom.setAlignment(Pos.CENTER);
            labelPrenom.setPadding(new Insets(5));

            Label labelPoste = new Label("Spécial");
            labelPoste.setAlignment(Pos.CENTER);
            labelPoste.setPadding(new Insets(5));

            Label labelEmail = new Label(acteurAAjouter.getAdresseMail());
            labelEmail.setAlignment(Pos.CENTER);
            labelEmail.setPadding(new Insets(5));

            acteurElement.setHalignment(labelNom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelPrenom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelPoste, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelEmail, HPos.CENTER); // Centrer horizontalement le Label dans la cellule

            acteurElement.setValignment(labelNom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelPrenom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelPoste, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelEmail, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule

            acteurElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
            acteurElement.add(labelPrenom, 0, 1); // Colonne 0, Ligne 1
            acteurElement.add(labelPoste, 1, 0); // Colonne 1, Ligne 0
            acteurElement.add(labelEmail, 1, 1); // Colonne 1, Ligne 1

            listeActeurSpeciale.getChildren().add(acteurElement);
        }

        Stage stage = (Stage) btnAjoutActeurSpeciale.getScene().getWindow();
        stage.close();
    }



    @FXML
    public void onAddVoitureEcurieButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutVoitureEcurie.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'une Voiture pour l'écurie");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        // Ajout des voitures à la combobox
        for (Voiture voiture : voituresCrees) {
            comboboxSelectionnerVoiture.getItems().add(voiture.getNom() + " " + voiture.getNumVoiture() + " id : " + voiture.getIdVoiture());
        }
    }

    private List<Voiture> voituresEcurie = new ArrayList<>();

    @FXML
    public void onAjoutVoiture() {
        String valeurCombobox = comboboxSelectionnerVoiture.getValue();
        UUID idVoiture = extractUUID(valeurCombobox);

        // Rechercher la voiture dans la liste des voitures créées
        Voiture voitureAAjouter = null;
        for (Voiture voiture : voituresCrees) {
            if (voiture.getIdVoiture().equals(idVoiture)) {
                voitureAAjouter = voiture;
                break;
            }
        }

        if (voitureAAjouter != null) {
            // Vérifier si la voiture est déjà dans voituresEcurie
            boolean voitureDejaAjoutee = false;
            for (Voiture v : voituresEcurie) {
                if (v.getIdVoiture().equals(idVoiture)) {
                    voitureDejaAjoutee = true;
                    break;
                }
            }

            if (!voitureDejaAjoutee) {
                // Ajouter la voiture à voituresEcurie
                voituresEcurie.add(voitureAAjouter);
            }

            // Créer et configurer l'élément visuel (GridPane)
            GridPane voitureElement = new GridPane();

            // Ajouter des contraintes de colonnes
            ColumnConstraints col1 = new ColumnConstraints();
            col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
            ColumnConstraints col2 = new ColumnConstraints();
            col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible
            voitureElement.getColumnConstraints().addAll(col1, col2);

            voitureElement.setAlignment(Pos.TOP_CENTER);
            voitureElement.setStyle("-fx-border-color: black;");
            voitureElement.getStyleClass().add("historiqueElement");
            voitureElement.setPadding(new Insets(5));

            // Créer les labels pour les informations de la voiture et du pilote
            Label labelNomVoiture = new Label(voitureAAjouter.getNom());
            labelNomVoiture.setAlignment(Pos.CENTER);
            labelNomVoiture.setPadding(new Insets(5));

            Label labelNumVoiture = new Label("Numéro : " + voitureAAjouter.getNumVoiture());
            labelNumVoiture.setAlignment(Pos.CENTER);
            labelNumVoiture.setPadding(new Insets(5));

            Label labelChevaux = new Label("NbChevaux : " + voitureAAjouter.getFicheTechnique().getNbChevaux());
            labelChevaux.setAlignment(Pos.CENTER);
            labelChevaux.setPadding(new Insets(5));

            // Rechercher le pilote parmi les acteurs de la voiture
            Acteur pilote = null;
            for (Acteur acteur : voitureAAjouter.getActeurs()) {
                if (acteur.getPoste() == EnumPoste.Pilote) {
                    pilote = acteur;
                    break;
                }
            }

            Label labelPilote = new Label("Non assigné");
            if (pilote != null) {
                labelPilote = new Label("Pilote : " + pilote.getNom() + " " + pilote.getPrenom());
            }
            labelPilote.setAlignment(Pos.CENTER);
            labelPilote.setPadding(new Insets(5));

            voitureElement.setHalignment(labelNomVoiture, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            voitureElement.setHalignment(labelNumVoiture, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            voitureElement.setHalignment(labelChevaux, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            voitureElement.setHalignment(labelPilote, HPos.CENTER); // Centrer horizontalement le Label dans la cellule

            voitureElement.setValignment(labelNomVoiture, VPos.CENTER); // Centrer verticalement le Label dans la cellule
            voitureElement.setValignment(labelNumVoiture, VPos.CENTER); // Centrer verticalement le Label dans la cellule
            voitureElement.setValignment(labelChevaux, VPos.CENTER); // Centrer verticalement le Label dans la cellule
            voitureElement.setValignment(labelPilote, VPos.CENTER); // Centrer verticalement le Label dans la cellule

            voitureElement.add(labelNomVoiture, 0, 0); // Colonne 0, Ligne 0
            voitureElement.add(labelNumVoiture, 1, 0); // Colonne 1, Ligne 0
            voitureElement.add(labelChevaux, 0, 1); // Colonne 0, Ligne 1
            voitureElement.add(labelPilote, 1, 1); // Colonne 1, Ligne 1

            // Ajouter le GridPane à votre interface utilisateur
            listeVoitureEcurie.getChildren().add(voitureElement);

            // Fermer la fenêtre de sélection de voiture
            Stage stage = (Stage) btnAjoutVoiture.getScene().getWindow();
            stage.close();
        }
    }



    @FXML
    public void onAddActeurEcurieButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurEcurie.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle(Fr.CHOIX_ACTEUR.getText());

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        // Initialiser la combobox avec les acteurs appropriés
        for (int i = 0; i < acteursCrees.size(); i++) {
            comboBoxSelectionActeurEcurie.getItems().addAll(acteursCrees.get(i).getNom() + " " + acteursCrees.get(i).getPrenom() + " id : " + acteursCrees.get(i).getIdActeur());
        }
    }

    private List<Acteur> acteursEcurie = new ArrayList<>();
    @FXML
    public void onAjoutActeurEcurie() {
        String valeurCombobox = comboBoxSelectionActeurEcurie.getValue();
        UUID idActeur = extractUUID(valeurCombobox);

        GridPane acteurElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        acteurElement.getColumnConstraints().addAll(col1, col2);

        acteurElement.setAlignment(Pos.TOP_CENTER);
        acteurElement.setStyle("-fx-border-color: black;");
        acteurElement.getStyleClass().add("historiqueElement");
        acteurElement.setPadding(new Insets(5));

        Acteur acteurAAjouter = null;

        for (Acteur acteur : acteursCrees) {
            if (acteur.getIdActeur().compareTo(idActeur) == 0) {
                acteurAAjouter = acteur;
                break;
            }
        }

        if (acteurAAjouter != null) {
            acteursEcurie.add(acteurAAjouter); // Ajouter l'acteur à la liste des acteurs de l'écurie

            Label labelNom = new Label(acteurAAjouter.getNom());
            labelNom.setAlignment(Pos.CENTER);
            labelNom.setPadding(new Insets(5));

            Label labelPrenom = new Label(acteurAAjouter.getPrenom());
            labelPrenom.setAlignment(Pos.CENTER);
            labelPrenom.setPadding(new Insets(5));

            Label labelPoste = new Label("Membre");
            labelPoste.setAlignment(Pos.CENTER);
            labelPoste.setPadding(new Insets(5));

            Label labelEmail = new Label(acteurAAjouter.getAdresseMail());
            labelEmail.setAlignment(Pos.CENTER);
            labelEmail.setPadding(new Insets(5));

            acteurElement.setHalignment(labelNom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelPrenom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelPoste, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelEmail, HPos.CENTER); // Centrer horizontalement le Label dans la cellule

            acteurElement.setValignment(labelNom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelPrenom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelPoste, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelEmail, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule

            acteurElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
            acteurElement.add(labelPrenom, 0, 1); // Colonne 0, Ligne 1
            acteurElement.add(labelPoste, 1, 0); // Colonne 1, Ligne 0
            acteurElement.add(labelEmail, 1, 1); // Colonne 1, Ligne 1

            ListeActeurEcurie.getChildren().add(acteurElement);
        }

        Stage stage = (Stage) btnAjoutActeurEcurie.getScene().getWindow();
        stage.close();
    }


    @FXML
    public void onCreerEcurieButton() throws IOException, AucunActeursDansEcurie, AucuneVoituresDansEcurie {
        String nomEcurie = texteFieldNomEcurie.getText();

        if (nomEcurie == null || nomEcurie.trim().isEmpty()) {
            throw new IOException("Le nom de l'écurie ne doit pas être vide.");
        }

        // Création de l'écurie avec les acteurs et voitures
        Ecurie ecurie = new Ecurie(nomEcurie, new HashSet<>(voituresEcurie), new HashSet<>(acteursEcurie));


        // Ajouter l'écurie à la liste des écuries créées
        ecuriesCrees.add(ecurie);

        // Mettre à jour l'interface utilisateur
        GridPane ecurieElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        ecurieElement.getColumnConstraints().addAll(col1, col2);

        ecurieElement.setAlignment(Pos.TOP_CENTER);
        ecurieElement.setStyle("-fx-border-color: black;");
        ecurieElement.setPadding(new Insets(5));

        Label labelNomEcurie = new Label("Nom: " + nomEcurie);
        labelNomEcurie.setAlignment(Pos.CENTER);
        labelNomEcurie.setPadding(new Insets(5));

        // Créer une chaîne de caractères pour les acteurs
        StringBuilder acteursString = new StringBuilder();
        for (Acteur acteur : acteursEcurie) {
            acteursString.append(acteur.getNom()).append(" ").append(acteur.getPrenom()).append(" (").append(acteur.getPoste()).append(")\n");
        }

        Label labelActeurs = new Label("Acteurs:\n" + acteursString.toString());
        labelActeurs.setAlignment(Pos.CENTER);
        labelActeurs.setPadding(new Insets(5));

        // Créer une chaîne de caractères pour les voitures
        StringBuilder voituresString = new StringBuilder();
        for (Voiture voiture : voituresEcurie) {
            voituresString.append(voiture.getNom()).append(" (Numéro: ").append(voiture.getNumVoiture()).append(")\n");
        }

        Label labelVoitures = new Label("Voitures:\n" + voituresString.toString());
        labelVoitures.setAlignment(Pos.CENTER);
        labelVoitures.setPadding(new Insets(5));

        // Ajout des labels au GridPane
        ecurieElement.add(labelNomEcurie, 0, 0); // Colonne 0, Ligne 0
        ecurieElement.add(labelActeurs, 1, 0); // Colonne 1, Ligne 0
        ecurieElement.add(labelVoitures, 0, 1); // Colonne 0, Ligne 1 et Colonne 1, Ligne 1

        // Ajouter le GridPane au conteneur principal (par exemple un VBox ou un ScrollPane)
        vboxHistoriqueEcurie.getChildren().add(ecurieElement);

        // Réinitialiser les champs de texte et les sélections après l'ajout de l'écurie
        texteFieldNomEcurie.setText("");
        acteursEcurie.clear(); // Réinitialiser la liste des acteurs pour la prochaine écurie
        voituresEcurie.clear(); // Réinitialiser la liste des voitures pour la prochaine écurie

        // Supprimer les affichages des acteurs et des voitures ajoutés
        ListeActeurEcurie.getChildren().clear();
        listeVoitureEcurie.getChildren().clear();
    }





    @FXML
    public void onFicheTechniqueButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fr/uga/iut2/genevent/vue/ficheTechniqueVoiture.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Fiche technique");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        comboboxMotricite.getItems().removeAll(comboboxMotricite.getItems());

        // Initialisation des différents postes dans la comboboxMotricite
        comboboxMotricite.getItems().addAll(
                EnumMotricite.AWD.getText(),
                EnumMotricite.RWD.getText(),
                EnumMotricite.FWD.getText()
        );

        comboboxRefroidissement.getItems().removeAll(comboboxRefroidissement.getItems());

        // Initialisation des différents postes dans la comboboxMotricite
        comboboxRefroidissement.getItems().addAll(
                EnumRefroidissement.Air.getText(),
                EnumRefroidissement.Liquide.getText()
        );
    }

    @FXML
    public void onAddPiloteVoitureButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurVoiture.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'un acteur");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        for (int i = 0; i < acteursCrees.size(); i++) {

            if (acteursCrees.get(i).getPoste() == EnumPoste.Pilote
                    | acteursCrees.get(i).getPoste() == EnumPoste.Copilote) {
                comboboxSelectionnerActeurVoiture.getItems().addAll(acteursCrees.get(i).getNom() + " "
                        + acteursCrees.get(i).getPrenom() + " id : " + acteursCrees.get(i).getIdActeur());

            }
        }
    }

    public static UUID extractUUID(String input) {
        // Définir le motif regex pour rechercher "id : " suivi d'un UUID
        Pattern pattern = Pattern.compile("\\b(id\\s*:\\s*)([a-f0-9]{8}-([a-f0-9]{4}-){3}[a-f0-9]{12})\\b",
                Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(input);

        // Rechercher le motif dans la chaîne d'entrée
        if (matcher.find()) {
            // Récupérer le groupe capturé (UUID)
            String uuidStr = matcher.group(2); // Le groupe 2 correspond à l'UUID capturé

            // Convertir la chaîne UUID en objet UUID
            UUID uuid = UUID.fromString(uuidStr);
            return uuid;
        } else {
            return null; // Retourner null si aucun UUID n'est trouvé
        }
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
                EnumTypeSurface.Gravier.getText());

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


    private LocalDate parseDate(String dateText) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            return LocalDate.parse(dateText, formatter);
        } catch (DateTimeParseException e) {
            return null; // Return null if the date format is invalid
        }
    }

    @FXML
    public void verifPosteActeur() throws IOException {

        if (comboBoxPosteActeur.getValue() != null && (comboBoxPosteActeur.getValue().compareToIgnoreCase("pilote") == 0
                | comboBoxPosteActeur.getValue().compareToIgnoreCase("copilote") == 0)) {

            textFieldNumLicenceActeur.setDisable(false);
            labelLicenceActeur.setDisable(false);
        } else {
            textFieldNumLicenceActeur.setDisable(true);
            labelLicenceActeur.setDisable(true);
        }
    }

    private static String capitalizeFirstLetter(String input) {
        // Transformer la première lettre en majuscule et le reste en minuscules
        String firstLetter = input.substring(0, 1).toUpperCase();
        String restOfString = input.substring(1).toLowerCase();

        // Retourner la chaîne transformée
        return firstLetter + restOfString;
    }

    @FXML
    public void onCreerActeurButtonn() throws IOException {


        if (textFieldNomActeur.getText().isEmpty() | textFieldPrenomActeur.getText().isEmpty() | textFieldTelephoneActeur.getText().isEmpty()
        | textFieldEmailActeur.getText().isEmpty() | textFieldNaissanceActeur.getText().isEmpty() | comboBoxPosteActeur.getValue() == null ||
                (((comboBoxPosteActeur.getValue().equals(EnumPoste.Pilote.getText()) | comboBoxPosteActeur.getValue().equals(EnumPoste.Copilote.getText())) && textFieldNumLicenceActeur.getText().isEmpty()))) {
            if (hboxCreerButton.getChildren().size() < 3) {
                Label erreur = new Label("Erreur, un champ est vide !");
                erreur.setStyle("-fx-text-fill: red;");
                hboxCreerButton.getChildren().add(0,erreur);
            }

        } else if (! isValidEmail(textFieldEmailActeur.getText())) {
            Label erreur = new Label("Erreur,le mail doit contenir un @ !");
            erreur.setStyle("-fx-text-fill: red;");

            if (hboxCreerButton.getChildren().size() == 3) {
                hboxCreerButton.getChildren().remove(0);
            }
            hboxCreerButton.getChildren().add(0,erreur);
        } else {
            String nom = capitalizeFirstLetter(textFieldNomActeur.getText());
            String prenom = capitalizeFirstLetter(textFieldPrenomActeur.getText());
            String numtelText = textFieldTelephoneActeur.getText();
            long numetel = Integer.parseInt(numtelText);
            String mail = textFieldEmailActeur.getText().toLowerCase();
            LocalDate dateDeNaissance = parseDate(textFieldNaissanceActeur.getText());
            String poste = comboBoxPosteActeur.getValue();
            Long numLicence;

            if (!textFieldNumLicenceActeur.isDisable()) {
                numLicence = Long.valueOf(textFieldNumLicenceActeur.getText());
            }else {
                numLicence = null;
            }


            GridPane historiqueElement = new GridPane();

            // Ajouter des contraintes de colonnes
            ColumnConstraints col1 = new ColumnConstraints();
            col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
            ColumnConstraints col2 = new ColumnConstraints();
            col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

            historiqueElement.getColumnConstraints().addAll(col1, col2);

            historiqueElement.setAlignment(Pos.TOP_CENTER);
            historiqueElement.setStyle("-fx-border-color: black;");
            historiqueElement.getStyleClass().add("historiqueElement");
            historiqueElement.setPadding(new Insets(5));

            Label labelNom = new Label(nom);
            labelNom.setAlignment(Pos.CENTER);
            labelNom.setPadding(new Insets(5));

            Label labelPrenom = new Label(prenom);
            labelPrenom.setAlignment(Pos.CENTER);
            labelPrenom.setPadding(new Insets(5));

            Label labelPoste = new Label(poste);
            labelPoste.setAlignment(Pos.CENTER);
            labelPoste.setPadding(new Insets(5));

            Label labelEmail = new Label(mail);
            labelEmail.setAlignment(Pos.CENTER);
            labelEmail.setPadding(new Insets(5));

            historiqueElement.setHalignment(labelNom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            historiqueElement.setHalignment(labelPrenom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            historiqueElement.setHalignment(labelPoste, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            historiqueElement.setHalignment(labelEmail, HPos.CENTER); // Centrer horizontalement le Label dans la cellule

            historiqueElement.setValignment(labelNom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans
                                                                                    // la cellule
            historiqueElement.setValignment(labelPrenom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label
                                                                                       // dans la cellule
            historiqueElement.setValignment(labelPoste, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans
                                                                                      // la cellule
            historiqueElement.setValignment(labelEmail, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans
                                                                                      // la cellule

            historiqueElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
            historiqueElement.add(labelPrenom, 0, 1); // Colonne 0, Ligne 1
            historiqueElement.add(labelPoste, 1, 0); // Colonne 1, Ligne 0
            historiqueElement.add(labelEmail, 1, 1); // Colonne 1, Ligne 1

            historiqueElement.setOnMouseClicked(event -> onClickHistoriqueActeurElement(event));

            vboxHistoriqueActeur.getChildren().add(historiqueElement);

            textFieldNumLicenceActeur.setText("");
            textFieldPrenomActeur.setText("");
            textFieldNomActeur.setText("");
            textFieldTelephoneActeur.setText("");
            textFieldEmailActeur.setText("");
            textFieldNaissanceActeur.setText("");
            comboBoxPosteActeur.setPromptText("Poste");
            comboBoxPosteActeur.setValue(null);

            EnumPoste posteEnum = EnumPoste.fromText(poste);

            if (numLicence != null) {

                acteursCrees.add(new Acteur(nom, prenom, numetel, mail, posteEnum, dateDeNaissance, numLicence));
            }else {
                acteursCrees.add(new Acteur(nom, prenom, numetel, mail, posteEnum, dateDeNaissance));
            }
            if (hboxCreerButton.getChildren().size() == 3){
                hboxCreerButton.getChildren().remove(0);
            }
        }
    }


    @FXML
    public void onAjoutActeurVoiture() throws IOException {
        String valeurCombobox = comboboxSelectionnerActeurVoiture.getValue();
        UUID idPilote = extractUUID(valeurCombobox);

        GridPane acteurElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        acteurElement.getColumnConstraints().addAll(col1, col2);

        acteurElement.setAlignment(Pos.TOP_CENTER);
        acteurElement.setStyle("-fx-border-color: black;");
        acteurElement.getStyleClass().add("historiqueElement");
        acteurElement.setPadding(new Insets(5));

        Acteur acteurAAjouter = null;

        for (Acteur acteur : acteursCrees) {
            if (acteur.getIdActeur().compareTo(idPilote) == 0) {
                acteurAAjouter = acteur;
                break;
            }
        }

        if (acteurAAjouter != null) {
            acteursVoiture.add(acteurAAjouter); // Ajouter l'acteur à la liste des acteurs de la voiture


            Label labelNom = new Label(acteurAAjouter.getNom());
            labelNom.setAlignment(Pos.CENTER);
            labelNom.setPadding(new Insets(5));

            Label labelPrenom = new Label(acteurAAjouter.getPrenom());
            labelPrenom.setAlignment(Pos.CENTER);
            labelPrenom.setPadding(new Insets(5));


            Label labelPoste = new Label("Pilote");
            labelPoste.setAlignment(Pos.CENTER);
            labelPoste.setPadding(new Insets(5));


            Label labelEmail = new Label(acteurAAjouter.getAdresseMail());
            labelEmail.setAlignment(Pos.CENTER);
            labelEmail.setPadding(new Insets(5));

            acteurElement.setHalignment(labelNom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelPrenom, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelPoste, HPos.CENTER); // Centrer horizontalement le Label dans la cellule
            acteurElement.setHalignment(labelEmail, HPos.CENTER); // Centrer horizontalement le Label dans la cellule


            acteurElement.setValignment(labelNom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelPrenom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelPoste, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
            acteurElement.setValignment(labelEmail, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule


            acteurElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
            acteurElement.add(labelPrenom, 0, 1); // Colonne 0, Ligne 1
            acteurElement.add(labelPoste, 1, 0); // Colonne 1, Ligne 0
            acteurElement.add(labelEmail, 1, 1); // Colonne 1, Ligne 1

            vboxListePiloteVoiture.getChildren().add(acteurElement);
        }


        Stage stage = (Stage) btnAjoutActeurVoiture.getScene().getWindow();
        stage.close();
    }



    // PARTIE FICHE TECNIQUE
    @FXML
    public void setBtnAnnulerFicheTechnique(ActionEvent event) {
        Stage stage = (Stage) btnAnnulerFicheTechnique.getScene().getWindow();
        stage.close();
    }

    private static boolean isValidEmail(String email){
            final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
            final Pattern pattern = Pattern.compile(EMAIL_PATTERN);

            if (email == null) {
                return false;
            }
            Matcher matcher = pattern.matcher(email);
            return matcher.matches();
    }


    @FXML
    public void creerFicheTechnique(ActionEvent event) throws NbChevauxErreurException, NbCylindreException, PoidsVideException, CylindreeErreurException, CoupleErreurException {
        // Récupération des valeurs des champs
        String poidsVideText = textFieldPoids.getText();
        String nbChevauxText = textFieldNbChevaux.getText();
        String coupleText = textFieldNbCouple.getText();
        String nombreCylindreText = textFieldNbCylindre.getText();
        String cylindreText = TextFieldCylindree.getText();

        // Récupération des valeurs numériques
        boolean turbo = btnRadioTurboOui.isSelected();
        int poidsVideVoiture = Integer.parseInt(poidsVideText);
        int nbChevaux = Integer.parseInt(nbChevauxText);
        int couple = Integer.parseInt(coupleText);
        int nombreCylindre = Integer.parseInt(nombreCylindreText);
        float cylindree = Float.parseFloat(cylindreText);

        // Récupération de la motricité
        String itemMotricite = comboboxMotricite.getSelectionModel().getSelectedItem();
        EnumMotricite motricite = EnumMotricite.fromText(itemMotricite);

        // Récupération du type de refroidissement
        String itemRefroidissement = comboboxRefroidissement.getSelectionModel().getSelectedItem();
        EnumRefroidissement refroidissement = EnumRefroidissement.fromText(itemRefroidissement);

        // Création de la fiche technique
        ficheTechnique = new FicheTechnique(motricite, poidsVideVoiture, refroidissement, cylindree, nbChevaux, nombreCylindre, turbo, couple);

        // Création du conteneur graphique pour la fiche technique
        GridPane ficheTechniqueElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        ficheTechniqueElement.getColumnConstraints().addAll(col1, col2);

        ficheTechniqueElement.setAlignment(Pos.TOP_CENTER);
        ficheTechniqueElement.setStyle("-fx-border-color: black;");
        ficheTechniqueElement.setPadding(new Insets(5));

        // Ajout des labels avec les données de la fiche technique
        Label labelPoidsVide = new Label("Poids à vide: " + poidsVideVoiture + " kg");
        labelPoidsVide.setAlignment(Pos.CENTER);
        labelPoidsVide.setPadding(new Insets(5));

        Label labelNbChevaux = new Label("Nombre de chevaux: " + nbChevaux + " ch");
        labelNbChevaux.setAlignment(Pos.CENTER);
        labelNbChevaux.setPadding(new Insets(5));

        Label labelCouple = new Label("Couple: " + couple + " nm");
        labelCouple.setAlignment(Pos.CENTER);
        labelCouple.setPadding(new Insets(5));

        Label labelNbCylindres = new Label("Nombre de cylindres: " + nombreCylindre);
        labelNbCylindres.setAlignment(Pos.CENTER);
        labelNbCylindres.setPadding(new Insets(5));

        Label labelCylindree = new Label("Cylindrée: " + cylindree + " litre(s)");
        labelCylindree.setAlignment(Pos.CENTER);
        labelCylindree.setPadding(new Insets(5));

        Label labelTurbo = new Label("Turbo: " + (turbo ? "Oui" : "Non"));
        labelTurbo.setAlignment(Pos.CENTER);
        labelTurbo.setPadding(new Insets(5));

        Label labelMotricite = new Label("Motricité: " + motricite.getText());
        labelMotricite.setAlignment(Pos.CENTER);
        labelMotricite.setPadding(new Insets(5));

        Label labelRefroidissement = new Label("Refroidissement: " + refroidissement.getText());
        labelRefroidissement.setAlignment(Pos.CENTER);
        labelRefroidissement.setPadding(new Insets(5));

        // Ajout des labels au GridPane
        ficheTechniqueElement.add(labelPoidsVide, 0, 0); // Colonne 0, Ligne 0
        ficheTechniqueElement.add(labelNbChevaux, 1, 0); // Colonne 1, Ligne 0
        ficheTechniqueElement.add(labelCouple, 0, 1); // Colonne 0, Ligne 1
        ficheTechniqueElement.add(labelNbCylindres, 1, 1); // Colonne 1, Ligne 1
        ficheTechniqueElement.add(labelCylindree, 0, 2); // Colonne 0, Ligne 2
        ficheTechniqueElement.add(labelTurbo, 1, 2); // Colonne 1, Ligne 2
        ficheTechniqueElement.add(labelMotricite, 0, 3); // Colonne 0, Ligne 3
        ficheTechniqueElement.add(labelRefroidissement, 1, 3); // Colonne 1, Ligne 3

        // Ajouter le GridPane au ScrollPane
        afficheFicheTechnique.setContent(ficheTechniqueElement);

        // Fermer la fenêtre actuelle
        Stage stage = (Stage) btnEnregistrerFicheTechnique.getScene().getWindow();
        stage.close();
    }


    private FicheTechnique ficheTechnique;
    private List<Acteur> acteursVoiture = new ArrayList<>(); // Pour stocker les acteurs sélectionnés


    public void onCreerVoitureButton() throws IOException, NbChevauxErreurException, NbCylindreException, PoidsVideException, CylindreeErreurException, CoupleErreurException {
        int numvoiture = Integer.parseInt(textFieldNumVoiture.getText());
        String nomVoiture = textFieldNomVoiture.getText();

        if (ficheTechnique == null) {
            throw new IOException("La fiche technique n'a pas été créée.");
        }

        Voiture voiture = new Voiture(
                nomVoiture,
                numvoiture,
                ficheTechnique.getMotricite(),
                ficheTechnique.getPoidsVide(),
                ficheTechnique.getRefroidissement(),
                ficheTechnique.getCylindree(),
                ficheTechnique.getNbChevaux(),
                ficheTechnique.getNbCylindre(),
                ficheTechnique.isTurbo(),
                ficheTechnique.getCouple()
        );

        for (Acteur acteur : acteursVoiture) {
            voiture.addActeur(acteur);
        }

        // Ajouter la voiture à la liste des voitures créées
        voituresCrees.add(voiture);

        // Mettre à jour l'interface utilisateur
        GridPane voitureElement = new GridPane();

        // Ajouter des contraintes de colonnes
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50); // Première colonne avec 50% de la largeur disponible
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50); // Deuxième colonne avec 50% de la largeur disponible

        voitureElement.getColumnConstraints().addAll(col1, col2);

        voitureElement.setAlignment(Pos.TOP_CENTER);
        voitureElement.setStyle("-fx-border-color: black;");
        voitureElement.setPadding(new Insets(5));

        Label labelNom = new Label("Nom: " + nomVoiture);
        labelNom.setAlignment(Pos.CENTER);
        labelNom.setPadding(new Insets(5));

        Label labelNum = new Label("Numéro: " + numvoiture);
        labelNum.setAlignment(Pos.CENTER);
        labelNum.setPadding(new Insets(5));

        // Rechercher les acteurs avec les postes Pilote et Copilote
        Acteur pilote = acteursVoiture.stream().filter(a -> a.getPoste().equals(EnumPoste.Pilote)).findFirst().orElse(null);
        Acteur copilote = acteursVoiture.stream().filter(a -> a.getPoste().equals(EnumPoste.Copilote)).findFirst().orElse(null);

        Label labelPilote = new Label("Pilote: " + (pilote != null ? pilote.getNom() + " " + pilote.getPrenom() : "N/A"));
        labelPilote.setAlignment(Pos.CENTER);
        labelPilote.setPadding(new Insets(5));

        Label labelCopilote = new Label("Copilote: " + (copilote != null ? copilote.getNom() + " " + copilote.getPrenom() : "N/A"));
        labelCopilote.setAlignment(Pos.CENTER);
        labelCopilote.setPadding(new Insets(5));

        // Ajout des labels au GridPane
        voitureElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
        voitureElement.add(labelNum, 1, 0); // Colonne 1, Ligne 0
        voitureElement.add(labelPilote, 0, 1); // Colonne 0, Ligne 1
        voitureElement.add(labelCopilote, 1, 1); // Colonne 1, Ligne 1

        // Ajouter le GridPane au conteneur principal (par exemple un VBox ou un ScrollPane)
        vboxHistoriqueVoiture.getChildren().add(voitureElement);

        // Réinitialiser les champs de texte et les sélections après l'ajout de la voiture
        textFieldNumVoiture.setText("");
        textFieldNomVoiture.setText("");
        ficheTechnique = null; // Réinitialiser la fiche technique
        acteursVoiture.clear(); // Réinitialiser la liste des acteurs pour la prochaine voiture

        // Supprimer les éléments du GridPane associés à la fiche technique
        afficheFicheTechnique.setContent(null);

        // Supprimer les affichages des acteurs ajoutés
        vboxListePiloteVoiture.getChildren().clear();
    }

    @FXML
    public void onClickHistoriqueActeurElement(MouseEvent event) {

        GridPane gridpaneSource = (GridPane) event.getSource();

        String mail = "";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        btnEnregistrerActeur.setDisable(false);

        btnCreerActeur.setDisable(true);

        // for (javafx.scene.Node node : vboxHistoriqueActeur.getChildren()) {
        //     if (node instanceof GridPane) {
        //         GridPane gridPane = (GridPane) node;
                for (javafx.scene.Node child : gridpaneSource.getChildren()) {
                    if (child instanceof Label) {
                        Label label = (Label) child;
                        String text = label.getText();
                        if (isValidEmail(text)) {
                            mail = text;
                        }
                    }
                }
        //     }
        // }

        for (int i = 0; i < acteursCrees.size(); i++) {
            if (acteursCrees.get(i).getAdresseMail().compareTo(mail) == 0) {
                textFieldEmailActeur.setText(mail);
                textFieldNaissanceActeur.setText(acteursCrees.get(i).getDateNaissance().format(formatter));
                textFieldNomActeur.setText(acteursCrees.get(i).getNom());
                textFieldPrenomActeur.setText((acteursCrees.get(i).getPrenom()));
                textFieldTelephoneActeur.setText(String.valueOf(acteursCrees.get(i).getNumTelephone()));
                if (acteursCrees.get(i).getPoste() == EnumPoste.Pilote
                        | acteursCrees.get(i).getPoste() == EnumPoste.Copilote) {
                    comboBoxPosteActeur.setValue(acteursCrees.get(i).getPoste().getText());
                    textFieldNumLicenceActeur.setDisable(false);
                    textFieldNumLicenceActeur.setText(String.valueOf(acteursCrees.get(i).getNumLicence()));
                } else {
                    comboBoxPosteActeur.setValue(acteursCrees.get(i).getPoste().getText());
                }
                UUID idActeur = acteursCrees.get(i).getIdActeur();
                btnEnregistrerActeur.setOnAction(event2 -> {
                    try {
                        onEnregistrerActeurButton(event2, idActeur);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            }
        }

        if (hboxCreerButton.getChildren().size() == 3) {
            hboxCreerButton.getChildren().remove(0);
        }
    }

    public void onEnregistrerActeurButton(ActionEvent event, UUID idActeur) throws IOException {
        if (textFieldNomActeur.getText().isEmpty() | textFieldPrenomActeur.getText().isEmpty() | textFieldTelephoneActeur.getText().isEmpty()
                | textFieldEmailActeur.getText().isEmpty() | textFieldNaissanceActeur.getText().isEmpty() | comboBoxPosteActeur.getValue() == null ||
                (((comboBoxPosteActeur.getValue().equals(EnumPoste.Pilote.getText()) | comboBoxPosteActeur.getValue().equals(EnumPoste.Copilote.getText())) && textFieldNumLicenceActeur.getText().isEmpty()))) {
            if (hboxCreerButton.getChildren().size() < 3) {
                Label erreur = new Label("Erreur, un champ est vide !");
                erreur.setStyle("-fx-text-fill: red;");
                hboxCreerButton.getChildren().add(0,erreur);
            }
        }else if (! isValidEmail(textFieldEmailActeur.getText())) {
            Label erreur = new Label("Erreur,le mail doit contenir un @ !");
            erreur.setStyle("-fx-text-fill: red;");
            if (hboxCreerButton.getChildren().size() == 3) {
                hboxCreerButton.getChildren().remove(0);
            }
            hboxCreerButton.getChildren().add(0,erreur);

        }else {


            for (int i = 0; i < acteursCrees.size(); i++) {
                if (acteursCrees.get(i).getIdActeur().compareTo(idActeur) == 0) {

                    for (javafx.scene.Node node : vboxHistoriqueActeur.getChildren()) {
                        if (node instanceof GridPane) {
                            GridPane gridPane = (GridPane) node;
                            boolean found = false;

                            // Vérifier si l'un des labels contient le texte recherché
                            for (javafx.scene.Node child : gridPane.getChildren()) {
                                if (child instanceof Label) {
                                    Label label = (Label) child;
                                    if (label.getText().equals(acteursCrees.get(i).getAdresseMail())) {
                                        found = true;
                                        break;
                                    }
                                }
                            }

                            // Si le texte est trouvé, modifier tous les labels de ce GridPane
                            if (found) {
                                ArrayList<String> labelAMettre = new ArrayList<>();
                                labelAMettre.add(textFieldNomActeur.getText());
                                labelAMettre.add(textFieldPrenomActeur.getText());
                                labelAMettre.add(comboBoxPosteActeur.getValue());
                                labelAMettre.add(textFieldEmailActeur.getText());

                                int j = 0;

                                for (javafx.scene.Node child : gridPane.getChildren()) {
                                    if (child instanceof Label) {
                                        Label label = (Label) child;
                                        label.setText(labelAMettre.get(j));
                                    }
                                    j++;
                                }
                            }
                        }
                    }

                    acteursCrees.get(i).setNom(capitalizeFirstLetter(textFieldNomActeur.getText()));
                    acteursCrees.get(i).setPrenom(capitalizeFirstLetter(textFieldPrenomActeur.getText()));
                    acteursCrees.get(i).setNumTelephone(Integer.parseInt(textFieldTelephoneActeur.getText()));
                    acteursCrees.get(i).setAdresseMail(textFieldEmailActeur.getText().toLowerCase());
                    acteursCrees.get(i).setDateNaissance(parseDate(textFieldNaissanceActeur.getText()));
                    acteursCrees.get(i).setPoste(EnumPoste.fromText(comboBoxPosteActeur.getValue()));


                    if (EnumPoste.fromText(comboBoxPosteActeur.getValue()) == EnumPoste.Pilote
                            | EnumPoste.fromText(comboBoxPosteActeur.getValue()) == EnumPoste.Copilote) {
                        acteursCrees.get(i).setNumLicence(EnumPoste.fromText(comboBoxPosteActeur.getValue()),
                                Long.valueOf(textFieldNumLicenceActeur.getText()));
                    }
                }
            }
            if (hboxCreerButton.getChildren().size() == 3) {
                hboxCreerButton.getChildren().remove(0);
            }
            btnEnregistrerActeur.setDisable(true);
            btnCreerActeur.setDisable(false);

            textFieldNumLicenceActeur.setText("");
            textFieldPrenomActeur.setText("");
            textFieldNomActeur.setText("");
            textFieldTelephoneActeur.setText("");
            textFieldEmailActeur.setText("");
            textFieldNaissanceActeur.setText("");
            comboBoxPosteActeur.setPromptText("Poste");
            comboBoxPosteActeur.setValue(null);
        }
    }

    public void saisirUtilisateur() {
    }

    public void creerUtilisateur(IHM.InfosUtilisateur data) {
    }

    public void saisirEvenement() {
    }

    public void creerEvenement(IHM.InfosNouvelEvenement infos) {
    }


    // PARTIE FICHE TECNIQUE
    @FXML
    public void creerFicheTechnique() {
        String poidsVideText = textFieldPoids.getText();
        String nbChevauxText = textFieldNbChevaux.getText();
        String coupleText = textFieldNbCouple.getText();
        String nombreCylindreText = textFieldNbCylindre.getText();
        String cylindreText = TextFieldCylindree.getText();

        // Si le btnRadioTurbo n'est pas selectionner alors il n'y a pas de turbo
        boolean turbo = (btnRadioTurboOui.isSelected()) ? true : false;
        int poidsVideVoiture = Integer.parseInt(poidsVideText);
        int nbChevaux = Integer.parseInt(nbChevauxText);
        int couple = Integer.parseInt(coupleText);
        int nombreCylindre = Integer.parseInt(nombreCylindreText);
        float cylindree = Float.parseFloat(cylindreText);

        // Récupération de la motricité
        String itemMotricite = comboboxMotricite.getSelectionModel().getSelectedItem();
        // Permet de selectionner dans l'enumeration le bon element
        EnumMotricite motricite = EnumMotricite.fromText(itemMotricite);

        // Récupération du type de refroidissement
        String itemRefroidissement = comboboxRefroidissement.getSelectionModel().getSelectedItem();
        // Permet de selectionner dans l'enumeration le bon element
        EnumRefroidissement refroidissement = EnumRefroidissement.fromText(itemRefroidissement);
    }
}
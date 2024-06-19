package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Acteur;
import fr.uga.iut2.genevent.modele.Ecurie;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumRefroidissement;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;

import fr.uga.iut2.genevent.modele.Speciale;
import fr.uga.iut2.genevent.modele.Voiture;
import fr.uga.iut2.genevent.modele.Enum.EnumPoste;
import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;
import fr.uga.iut2.genevent.util.languages.Fr;
import fr.uga.iut2.genevent.vue.IHM;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    }

    @FXML
    public void onAddEcurieSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutEcurieSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'une écurie");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @FXML
    public void onAddActeurSpecialeButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurSpeciale.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'un acteur");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @FXML
    public void onAddVoitureEcurieButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutVoitureEcurie.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'une Voiture pour l'écurie");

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

    @FXML
    public void onFicheTechniqueButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ficheTechniqueVoiture.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Fiche technique");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();
    }

    @FXML
    public void onAddPiloteVoitureButton() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fr/uga/iut2/genevent/vue/ajoutActeurVoiture.fxml"));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle("Choix d'un acteur");

        Scene scene = new Scene(fxmlLoader.load());

        fenetre.setScene(scene);
        fenetre.show();

        for (int i = 0; i < acteursCrees.size(); i++) {
            if (acteursCrees.get(i).getPoste() == EnumPoste.Pilote | acteursCrees.get(i).getPoste() == EnumPoste.Copilote) {
                comboboxSelectionnerActeurVoiture.getItems().addAll( acteursCrees.get(i).getNom() + " " + acteursCrees.get(i).getPrenom() + " id : " + acteursCrees.get(i).getIdActeur());
            }
        }
    }

    public static UUID extractUUID(String input) {
        // Définir le motif regex pour rechercher "id : " suivi d'un UUID
        Pattern pattern = Pattern.compile("\\b(id\\s*:\\s*)([a-f0-9]{8}-([a-f0-9]{4}-){3}[a-f0-9]{12})\\b", Pattern.CASE_INSENSITIVE);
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
        if (comboBoxPosteActeur.getValue() != null && ( comboBoxPosteActeur.getValue().compareToIgnoreCase("pilote") == 0 | comboBoxPosteActeur.getValue().compareToIgnoreCase("copilote") == 0 )) {
            textFieldNumLicenceActeur.setDisable(false);
            labelLicenceActeur.setDisable(false);
        }else {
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

        String nom = capitalizeFirstLetter(textFieldNomActeur.getText()) ;
        String prenom = capitalizeFirstLetter(textFieldPrenomActeur.getText()) ;
        String numtelText = textFieldTelephoneActeur.getText();
        long numetel = Integer.parseInt(numtelText);
        String mail = textFieldEmailActeur.getText().toLowerCase();
        LocalDate dateDeNaissance = parseDate(textFieldNaissanceActeur.getText());
        String poste = comboBoxPosteActeur.getValue();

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


        historiqueElement.setValignment(labelNom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
        historiqueElement.setValignment(labelPrenom, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
        historiqueElement.setValignment(labelPoste, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule
        historiqueElement.setValignment(labelEmail, javafx.geometry.VPos.CENTER); // Centrer verticalement le Label dans la cellule


        historiqueElement.add(labelNom, 0, 0); // Colonne 0, Ligne 0
        historiqueElement.add(labelPrenom, 0, 1); // Colonne 0, Ligne 1
        historiqueElement.add(labelPoste, 1, 0); // Colonne 1, Ligne 0
        historiqueElement.add(labelEmail, 1, 1); // Colonne 1, Ligne 1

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

        acteursCrees.add(new Acteur(nom, prenom, numetel, mail, posteEnum, dateDeNaissance));
    }

    public void onAjoutActeurVoiture() throws IOException{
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

        for (int i = 0; i < acteursCrees.size(); i++) {
            if (acteursCrees.get(i).getIdActeur().compareTo(idPilote) == 0) {
                acteurAAjouter = acteursCrees.get(i);
                i = acteursCrees.size();
            }
        }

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

        Stage stage = (Stage) btnAjoutActeurVoiture.getScene().getWindow();

        stage.close();
    }


    public void onCreerVoitureButton() throws IOException{
        int numvoiture = Integer.parseInt(textFieldNumVoiture.getText());
        String nomVoiture = textFieldNomVoiture.getText();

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
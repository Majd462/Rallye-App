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
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface.parseTypeSurface;

public class Controleur implements Initializable {

    // Déclarations des éléments de la vue Rallye
    @FXML private TextField textFieldNomRallye, textFieldDateDebutRallye, textFieldDateFinRallye;
    @FXML private Button btnAddSpeciale, btnCreerRallye, btnEnregistrerRallye;
    @FXML private VBox listeSpecialeRallye, vboxHistoriqueRallye;

    // Déclarations des éléments de la vue Spéciale
    @FXML private TextField textFieldNomSpeciale, textFieldHeureSpeciale, textFieldDistanceSpeciale, textFieldDeniveleSpeciale, textFieldLieuDepartSpeciale, textFieldLieuArriveSpeciale;
    @FXML private ComboBox<String> comboBoxSurface;
    @FXML private Button btnAjouterActeurSpeciale, btnAjoutEcurie, btnEnregistrerSpeciale, btnCreerSpeciale;
    @FXML private VBox listeActeurSpeciale, listeEcurieSpeciale, vboxHistoriqueSpeciale;

    // Déclarations des éléments de la vue Ecurie
    @FXML private TextField texteFieldNomEcurie;
    @FXML private Button btnAjouterVoiture, btnAjouterActeurEcurie, btnEnregistrerEcurie, btnCreerEcurie;
    @FXML private VBox listeVoitureEcurie, ListeActeurEcurie, vboxHistoriqueEcurie;

    // Déclarations des éléments de la vue Voiture
    @FXML private TextField textFieldNumVoiture, textFieldNomVoiture;
    @FXML private Button btnFicheTechnique, btnAjouterPiloteCopilote, btnEnregistrerVoiture, btnCreerVoiture;
    @FXML private ScrollPane afficheFicheTechnique;
    @FXML private VBox vboxListePiloteVoiture, vboxHistoriqueVoiture;

    // Déclarations des éléments de la vue Acteur
    @FXML private TextField textFieldNumLicenceActeur, textFieldNomActeur, textFieldPrenomActeur, textFieldTelephoneActeur, textFieldEmailActeur, textFieldNaissanceActeur;
    @FXML private ComboBox<String> comboBoxPosteActeur;
    @FXML private Button btnEnregistrerActeur, btnCreerActeur;
    @FXML private VBox vboxHistoriqueActeur;
    @FXML private Label labelLicenceActeur;
    @FXML private HBox hboxCreerButton;

    // Déclarations des éléments de la vue Fiche Technique
    @FXML private TextField textFieldPoids, textFieldNbChevaux, textFieldNbCouple, textFieldNbCylindre, TextFieldCylindree;
    @FXML private RadioButton btnRadioTurboOui, btnRadioTurboNon;
    @FXML private ComboBox<String> comboboxMotricite, comboboxRefroidissement;
    @FXML private Button btnAnnulerFicheTechnique, btnEnregistrerFicheTechnique;

    // Déclarations des éléments de la vue ajout Spéciale
    @FXML private ComboBox<String> comboboxSelectionnerSpeciale;
    @FXML private Button btnAjoutSpeciale;

    // Déclarations des éléments de la vue ajout Voiture
    @FXML private ComboBox<String> comboboxSelectionnerVoiture;
    @FXML private Button btnAjoutVoiture;

    // Déclarations des éléments de la vue ajout Acteur (dans Ecurie)
    @FXML private ComboBox<String> comboBoxSelectionActeurEcurie;
    @FXML private Button btnAjoutActeurEcurie;

    // Déclarations des éléments de la vue ajout Acteur (dans Spéciale)
    @FXML private ComboBox<String> comboboxSelectionnerActeurSpeciale;
    @FXML private Button btnAjoutActeurSpeciale;

    // Déclarations des éléments de la vue ajout Acteur (dans Voiture)
    @FXML private ComboBox<String> comboboxSelectionnerActeurVoiture;
    @FXML private Button btnAjoutActeurVoiture;

    // Déclarations des éléments de la vue ajout Ecurie
    @FXML private ComboBox<String> comboboxSelectionnerEcurie;
    @FXML private Button btnAjoutEcurieSpeciale;

    //déclarations boutons de changement de pages

    @FXML Tab tab1, tab2, tab3, tab4, tab5;


    ArrayList<Acteur> acteursCrees = new ArrayList<>();
    ArrayList<Voiture> voituresCrees = new ArrayList<>();
    ArrayList<Ecurie> ecuriesCrees = new ArrayList<>();
    ArrayList<Speciale> specialesCrees = new ArrayList<>();
    ArrayList<Rallye> rallyesCrees = new ArrayList<>();

    // Listes pour creer les objets (qui sont temporaire et reinitialiser après la création d'un objet qui les utilisent)
    private List<Acteur> acteursSpeciales = new ArrayList<>();
    private HashSet<Speciale> specialesRallye = new HashSet<>();
    private HashSet<Ecurie> ecuriesSpeciales = new HashSet<>();
    private List<Voiture> voituresEcurie = new ArrayList<>();
    private List<Acteur> acteursEcurie = new ArrayList<>();
    private FicheTechnique ficheTechnique;
    private List<Acteur> acteursVoiture = new ArrayList<>(); // Pour stocker les acteurs sélectionnés


    // TOUTES LES METHODES QUI PERMETTENT LA CREATION DUN OBJET
    @FXML
    public void onCreerRallyeButton() throws ChronoErrorRallye {
        if (!validateTextFields(Arrays.asList(textFieldNomRallye, textFieldDateDebutRallye, textFieldDateFinRallye), hboxCreerButton, "Erreur, un champ est vide !")) {
            return;
        }

        String nomRallye = textFieldNomRallye.getText();
        LocalDate dateDebutRallye = parseDate(textFieldDateDebutRallye.getText());
        LocalDate dateFinRallye = parseDate(textFieldDateFinRallye.getText());
        int nbRallyes = listeSpecialeRallye.getChildren().size();

        List<Label> labels = Arrays.asList(
                new Label(nomRallye),
                new Label("Début : " + textFieldDateDebutRallye.getText()),
                new Label("Fin : " + textFieldDateFinRallye.getText()),
                new Label("Nb Spéciales" + String.valueOf(nbRallyes))
        );

        GridPane rallyElementHistorique = createGridPane(labels, 50, 50);
        vboxHistoriqueRallye.getChildren().add(rallyElementHistorique);

        ArrayList<Speciale> specialesDeRallye = new ArrayList<>();
        int j = 0;
        for (javafx.scene.Node node : listeSpecialeRallye.getChildren()) {
            if (node instanceof GridPane) {
                GridPane gridPane = (GridPane) node;
                for (javafx.scene.Node child : gridPane.getChildren()) {
                    if (child instanceof Label) {
                        Label label = (Label) child;
                        String text = label.getText();
                        UUID uuid = extractUUID(text);
                        if (uuid != null && specialesCrees.get(j).getIdSpeciale().compareTo(uuid) == 0) {
                            specialesDeRallye.add(specialesCrees.get(j));
                        }
                    }
                }
            }
            j++;
        }

        rallyesCrees.add(new Rallye(nomRallye, dateDebutRallye, dateFinRallye, specialesDeRallye));

        textFieldNomRallye.setText("");
        textFieldDateDebutRallye.setText("");
        textFieldDateFinRallye.setText("");
        listeSpecialeRallye.getChildren().clear();
    }

    @FXML
    public void onCreerSpecialeButton() throws IOException {
        List<TextField> textFields = Arrays.asList(textFieldNomSpeciale, textFieldHeureSpeciale, textFieldDistanceSpeciale, textFieldDeniveleSpeciale, textFieldLieuDepartSpeciale, textFieldLieuArriveSpeciale);
        if (!validateTextFields(textFields, hboxCreerButton, "Erreur, un champ est vide !")) {
            return;
        }

        String nomSpeciale = textFieldNomSpeciale.getText();
        LocalTime heureDebut = LocalTime.parse(textFieldHeureSpeciale.getText());
        int distance = Integer.parseInt(textFieldDistanceSpeciale.getText());
        int denivele = Integer.parseInt(textFieldDeniveleSpeciale.getText());
        String lieuDepart = textFieldLieuDepartSpeciale.getText();
        String lieuArrive = textFieldLieuArriveSpeciale.getText();
        EnumTypeSurface typeSurface = parseTypeSurface(comboBoxSurface.getValue());

        Speciale speciale = new Speciale(nomSpeciale, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuriesSpeciales, new HashSet<>(acteursSpeciales));
        specialesCrees.add(speciale);

        List<Label> labels = Arrays.asList(
                new Label("Nom: " + nomSpeciale),
                new Label("Heure de début: " + heureDebut),
                new Label("Distance: " + distance + " km"),
                new Label("Dénivelé: " + denivele + " m"),
                new Label("Lieu de départ: " + lieuDepart),
                new Label("Lieu d'arrivée: " + lieuArrive),
                new Label("Type de surface: " + typeSurface.getText()),
                new Label("Acteurs:\n" + acteursSpeciales.stream().map(a -> a.getNom() + " " + a.getPrenom() + " (" + a.getPoste() + ")").collect(Collectors.joining("\n")))
        );

        GridPane specialeElement = createGridPane(labels, 50, 50);
        vboxHistoriqueSpeciale.getChildren().add(specialeElement);

        textFieldNomSpeciale.setText("");
        textFieldHeureSpeciale.setText("");
        textFieldDistanceSpeciale.setText("");
        textFieldDeniveleSpeciale.setText("");
        textFieldLieuDepartSpeciale.setText("");
        textFieldLieuArriveSpeciale.setText("");
        comboBoxSurface.setValue(null);
        acteursSpeciales.clear();
        listeEcurieSpeciale.getChildren().clear();
        listeActeurSpeciale.getChildren().clear();
    }

    @FXML
    public void onCreerEcurieButton() throws IOException, AucunActeursDansEcurie, AucuneVoituresDansEcurie {
        if (!validateTextFields(Arrays.asList(texteFieldNomEcurie), hboxCreerButton, "Erreur, un champ est vide !")) {
            return;
        }

        String nomEcurie = texteFieldNomEcurie.getText();
        Ecurie ecurie = new Ecurie(nomEcurie, new HashSet<>(voituresEcurie), new HashSet<>(acteursEcurie));
        ecuriesCrees.add(ecurie);

        List<Label> labels = Arrays.asList(
                new Label("Nom: " + nomEcurie),
                new Label("Acteurs:\n" + acteursEcurie.stream().map(a -> a.getNom() + " " + a.getPrenom() + " (" + a.getPoste() + ")").collect(Collectors.joining("\n"))),
                new Label("Voitures:\n" + voituresEcurie.stream().map(v -> v.getNom() + " (Numéro: " + v.getNumVoiture() + ")").collect(Collectors.joining("\n")))
        );

        GridPane ecurieElement = createGridPane(labels, 50, 50);
        vboxHistoriqueEcurie.getChildren().add(ecurieElement);

        texteFieldNomEcurie.setText("");
        acteursEcurie.clear();
        voituresEcurie.clear();
        ListeActeurEcurie.getChildren().clear();
        listeVoitureEcurie.getChildren().clear();
    }

    @FXML
    public void onCreerVoitureButton() throws IOException, NbChevauxErreurException, NbCylindreException, PoidsVideException, CylindreeErreurException, CoupleErreurException {
        if (!validateTextFields(Arrays.asList(textFieldNumVoiture, textFieldNomVoiture), hboxCreerButton, "Erreur, un champ est vide !") || ficheTechnique == null) {
            throw new IOException("La fiche technique n'a pas été créée.");
        }

        int numvoiture = Integer.parseInt(textFieldNumVoiture.getText());
        String nomVoiture = textFieldNomVoiture.getText();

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

        voituresCrees.add(voiture);

        Acteur pilote = acteursVoiture.stream().filter(a -> a.getPoste().equals(EnumPoste.Pilote)).findFirst().orElse(null);
        Acteur copilote = acteursVoiture.stream().filter(a -> a.getPoste().equals(EnumPoste.Copilote)).findFirst().orElse(null);

        List<Label> labels = Arrays.asList(
                new Label("Nom: " + nomVoiture),
                new Label("Numéro: " + numvoiture),
                new Label("Pilote: " + (pilote != null ? pilote.getNom() + " " + pilote.getPrenom() : "N/A")),
                new Label("Copilote: " + (copilote != null ? copilote.getNom() + " " + copilote.getPrenom() : "N/A"))
        );

        GridPane voitureElement = createGridPane(labels, 50, 50);
        vboxHistoriqueVoiture.getChildren().add(voitureElement);

        textFieldNumVoiture.setText("");
        textFieldNomVoiture.setText("");
        ficheTechnique = null;
        acteursVoiture.clear();
        afficheFicheTechnique.setContent(null);
        vboxListePiloteVoiture.getChildren().clear();
    }

    @FXML
    public void onCreerActeurButtonn() throws IOException {
        List<TextField> textFields = Arrays.asList(textFieldNomActeur, textFieldPrenomActeur, textFieldTelephoneActeur, textFieldEmailActeur, textFieldNaissanceActeur);
        boolean licenceRequired = comboBoxPosteActeur.getValue() != null &&
                (comboBoxPosteActeur.getValue().equals(EnumPoste.Pilote.getText()) || comboBoxPosteActeur.getValue().equals(EnumPoste.Copilote.getText()));

        if (!validateTextFields(textFields, hboxCreerButton, "Erreur, un champ est vide !") || (licenceRequired && textFieldNumLicenceActeur.getText().isEmpty())) {
            return;
        }

        if (!isValidEmail(textFieldEmailActeur.getText())) {
            Label erreur = new Label("Erreur, le mail doit contenir un @ !");
            erreur.setStyle("-fx-text-fill: red;");
            if (hboxCreerButton.getChildren().size() == 3) {
                hboxCreerButton.getChildren().remove(0);
            }
            hboxCreerButton.getChildren().add(0, erreur);
            return;
        }

        String nom = capitalizeFirstLetter(textFieldNomActeur.getText());
        String prenom = capitalizeFirstLetter(textFieldPrenomActeur.getText());
        long numtel = Long.parseLong(textFieldTelephoneActeur.getText());
        String mail = textFieldEmailActeur.getText().toLowerCase();
        LocalDate dateDeNaissance = parseDate(textFieldNaissanceActeur.getText());
        String poste = comboBoxPosteActeur.getValue();
        Long numLicence = licenceRequired ? Long.valueOf(textFieldNumLicenceActeur.getText()) : null;

        List<Label> labels = Arrays.asList(
                new Label(nom),
                new Label(prenom),
                new Label(poste),
                new Label(mail)
        );

        GridPane acteurElement = createGridPane(labels, 50, 50);
        acteurElement.setOnMouseClicked(event -> onClickHistoriqueActeurElement(event));
        vboxHistoriqueActeur.getChildren().add(acteurElement);

        textFieldNumLicenceActeur.setText("");
        textFieldPrenomActeur.setText("");
        textFieldNomActeur.setText("");
        textFieldTelephoneActeur.setText("");
        textFieldEmailActeur.setText("");
        textFieldNaissanceActeur.setText("");
        comboBoxPosteActeur.setPromptText("Poste");
        comboBoxPosteActeur.setValue(null);

        EnumPoste posteEnum = EnumPoste.fromText(poste);
        Acteur acteur = (numLicence != null) ? new Acteur(nom, prenom, numtel, mail, posteEnum, dateDeNaissance, numLicence)
                : new Acteur(nom, prenom, numtel, mail, posteEnum, dateDeNaissance);
        acteursCrees.add(acteur);

        if (hboxCreerButton.getChildren().size() == 3) {
            hboxCreerButton.getChildren().remove(0);
        }
    }

    // TOUTES LES METHODES QUI PERMETTENT UN AJOUT
    public void onAjoutSpecialeRallye() {
        String valeurCombobox = comboboxSelectionnerSpeciale.getValue();
        if (valeurCombobox == null) {
            System.err.println("Erreur : aucune spéciale sélectionnée.");
            return;
        }

        UUID idSpeciale = extractUUID(valeurCombobox);
        System.out.println("UUID extrait : " + idSpeciale);

        Speciale specialeAAjouter = findEntityById(specialesCrees, idSpeciale, Speciale::getIdSpeciale);

        if (specialeAAjouter != null) {
            specialesRallye.add(specialeAAjouter);

            GridPane specialeElement = new GridPane();
            List<Label> labels = Arrays.asList(
                    new Label(specialeAAjouter.getNom()),
                    new Label("Heure de début: " + specialeAAjouter.getHeureDebut().toString()),
                    new Label("Distance: " + specialeAAjouter.getDistance() + " km"),
                    new Label("Dénivelé: " + specialeAAjouter.getDenivele() + " m"),
                    new Label("Lieu de départ: " + specialeAAjouter.getLieuDepart()),
                    new Label("Lieu d'arrivée: " + specialeAAjouter.getLieuArrive()),
                    new Label("Type de surface: " + specialeAAjouter.getTypeSurface().getText()),
                    new Label("id : " + specialeAAjouter.getIdSpeciale())
            );
            ajouterElementSpeciale(specialeElement, labels, createColumnConstraints());
            listeSpecialeRallye.getChildren().add(specialeElement);
        } else {
            System.err.println("Erreur : spéciale non trouvée.");
        }

        Stage stage = (Stage) btnAjoutSpeciale.getScene().getWindow();
        stage.close();
    }

    public void onAjoutEcurieSpeciale() {
        String valeurCombobox = comboboxSelectionnerEcurie.getValue();
        UUID idEcurie = extractUUID(valeurCombobox);

        Ecurie ecurieAAjouter = findEntityById(ecuriesCrees, idEcurie, Ecurie::getIdEcurie);

        if (ecurieAAjouter != null) {
            ecuriesSpeciales.add(ecurieAAjouter);

            GridPane ecurieElement = new GridPane();
            List<Label> labels = Arrays.asList(
                    new Label(ecurieAAjouter.getNom()),
                    new Label("Voitures : " + ecurieAAjouter.getVoitures().stream()
                            .map(Voiture::getNom)
                            .collect(Collectors.joining(", ")))
            );
            ajouterElementSpeciale(ecurieElement, labels, createColumnConstraints());
            listeEcurieSpeciale.getChildren().add(ecurieElement);
        }

        Stage stage = (Stage) btnAjoutEcurieSpeciale.getScene().getWindow();
        stage.close();
    }

    public void onAjoutActeurSpeciale() {
        String valeurCombobox = comboboxSelectionnerActeurSpeciale.getValue();
        UUID idActeur = extractUUID(valeurCombobox);

        Acteur acteurAAjouter = findEntityById(acteursCrees, idActeur, Acteur::getIdActeur);

        if (acteurAAjouter != null) {
            acteursSpeciales.add(acteurAAjouter);

            GridPane acteurElement = new GridPane();
            List<Label> labels = Arrays.asList(
                    new Label(acteurAAjouter.getNom()),
                    new Label(acteurAAjouter.getPrenom()),
                    new Label(acteurAAjouter.getPoste().getText()),
                    new Label(acteurAAjouter.getAdresseMail())
            );
            ajouterElementSpeciale(acteurElement, labels, createColumnConstraints());
            listeActeurSpeciale.getChildren().add(acteurElement);
        }

        Stage stage = (Stage) btnAjoutActeurSpeciale.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void onAjoutVoiture() {
        String valeurCombobox = comboboxSelectionnerVoiture.getValue();
        UUID idVoiture = extractUUID(valeurCombobox);

        Voiture voitureAAjouter = findEntityById(voituresCrees, idVoiture, Voiture::getIdVoiture);

        if (voitureAAjouter != null) {
            if (voituresEcurie.stream().noneMatch(v -> v.getIdVoiture().equals(idVoiture))) {
                voituresEcurie.add(voitureAAjouter);
            }

            GridPane voitureElement = new GridPane();
            List<Label> labels = Arrays.asList(
                    new Label(voitureAAjouter.getNom()),
                    new Label("Numéro : " + voitureAAjouter.getNumVoiture()),
                    new Label("NbChevaux : " + voitureAAjouter.getFicheTechnique().getNbChevaux()),
                    new Label(voitureAAjouter.getActeurs().stream()
                            .filter(acteur -> acteur.getPoste() == EnumPoste.Pilote)
                            .findFirst()
                            .map(pilote -> "Pilote : " + pilote.getNom() + " " + pilote.getPrenom())
                            .orElse("Non assigné"))
            );
            ajouterElementSpeciale(voitureElement, labels, createColumnConstraints());
            listeVoitureEcurie.getChildren().add(voitureElement);

            Stage stage = (Stage) btnAjoutVoiture.getScene().getWindow();
            stage.close();
        }
    }

    @FXML
    public void onAjoutActeurEcurie() {
        String valeurCombobox = comboBoxSelectionActeurEcurie.getValue();
        UUID idActeur = extractUUID(valeurCombobox);

        Acteur acteurAAjouter = findEntityById(acteursCrees, idActeur, Acteur::getIdActeur);

        if (acteurAAjouter != null) {
            acteursEcurie.add(acteurAAjouter);

            GridPane acteurElement = new GridPane();
            List<Label> labels = Arrays.asList(
                    new Label(acteurAAjouter.getNom()),
                    new Label(acteurAAjouter.getPrenom()),
                    new Label(acteurAAjouter.getPoste().getText()),
                    new Label(acteurAAjouter.getAdresseMail())
            );
            ajouterElementSpeciale(acteurElement, labels, createColumnConstraints());
            ListeActeurEcurie.getChildren().add(acteurElement);
        }

        Stage stage = (Stage) btnAjoutActeurEcurie.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void onAjoutActeurVoiture() throws IOException {
        String valeurCombobox = comboboxSelectionnerActeurVoiture.getValue();
        UUID idPilote = extractUUID(valeurCombobox);

        Acteur acteurAAjouter = findEntityById(acteursCrees, idPilote, Acteur::getIdActeur);

        if (acteurAAjouter != null) {
            acteursVoiture.add(acteurAAjouter);

            GridPane acteurElement = new GridPane();
            List<Label> labels = Arrays.asList(
                    new Label(acteurAAjouter.getNom()),
                    new Label(acteurAAjouter.getPrenom()),
                    new Label(acteurAAjouter.getPoste().getText()),
                    new Label(acteurAAjouter.getAdresseMail())
            );
            ajouterElementSpeciale(acteurElement, labels, createColumnConstraints());
            vboxListePiloteVoiture.getChildren().add(acteurElement);
        }

        Stage stage = (Stage) btnAjoutActeurVoiture.getScene().getWindow();
        stage.close();
    }

    // TOUT LES ON ADD
    @FXML
    public void onAddActeurEcurieButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ajoutActeurEcurie.fxml", Fr.CHOIX_ACTEUR.getText());
        peuplerComboboxAvecActeursEcurie(comboBoxSelectionActeurEcurie, acteursCrees);
    }

    @FXML
    public void onAddSpecialeButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ajoutSpeciale.fxml", Fr.CHOIX_SPECIALE.getText());
        peuplerComboboxAvecSpeciales(comboboxSelectionnerSpeciale, specialesCrees);
    }

    @FXML
    public void onAddEcurieSpecialeButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ajoutEcurieSpeciale.fxml", "Choix d'une écurie");
        peuplerComboboxAvecEcuries(comboboxSelectionnerEcurie, ecuriesCrees);
    }

    @FXML
    public void onAddActeurSpecialeButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ajoutActeurSpeciale.fxml", "Choix d'un acteur");
        peuplerComboboxAvecActeursSpeciale(comboboxSelectionnerActeurSpeciale, acteursCrees);
    }

    @FXML
    public void onAddVoitureEcurieButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ajoutVoitureEcurie.fxml", "Choix d'une Voiture pour l'écurie");
        peuplerComboboxAvecVoitures(comboboxSelectionnerVoiture, voituresCrees);
    }

    @FXML
    public void onAddPiloteVoitureButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ajoutActeurVoiture.fxml", "Choix d'un acteur");
        peuplerComboboxAvecPilotesEtCopilotes(comboboxSelectionnerActeurVoiture, acteursCrees);
    }

    @FXML
    public void onFicheTechniqueButton() throws IOException {
        afficherNouvelleFenetre("/fr/uga/iut2/genevent/vue/ficheTechniqueVoiture.fxml", "Fiche technique");
        comboboxMotricite.getItems().setAll(
                EnumMotricite.AWD.getText(),
                EnumMotricite.RWD.getText(),
                EnumMotricite.FWD.getText()
        );
        comboboxRefroidissement.getItems().setAll(
                EnumRefroidissement.Air.getText(),
                EnumRefroidissement.Liquide.getText()
        );
    }

    // PARTIE FICHE TECHNIQUE
    @FXML
    public void setBtnAnnulerFicheTechnique(ActionEvent event) {
        Stage stage = (Stage) btnAnnulerFicheTechnique.getScene().getWindow();
        stage.close();
    }

    private static boolean isValidEmail(String email) {
        final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        return email != null && pattern.matcher(email).matches();
    }

    @FXML
    public void creerFicheTechnique(ActionEvent event) throws NbChevauxErreurException, NbCylindreException, PoidsVideException, CylindreeErreurException, CoupleErreurException {
        try {
            // Récupération des valeurs des champs
            int poidsVideVoiture = Integer.parseInt(textFieldPoids.getText());
            int nbChevaux = Integer.parseInt(textFieldNbChevaux.getText());
            int couple = Integer.parseInt(textFieldNbCouple.getText());
            int nombreCylindre = Integer.parseInt(textFieldNbCylindre.getText());
            float cylindree = Float.parseFloat(TextFieldCylindree.getText());
            boolean turbo = btnRadioTurboOui.isSelected();

            EnumMotricite motricite = EnumMotricite.fromText(comboboxMotricite.getSelectionModel().getSelectedItem());
            EnumRefroidissement refroidissement = EnumRefroidissement.fromText(comboboxRefroidissement.getSelectionModel().getSelectedItem());

            ficheTechnique = new FicheTechnique(motricite, poidsVideVoiture, refroidissement, cylindree, nbChevaux, nombreCylindre, turbo, couple);

            GridPane ficheTechniqueElement = createFicheTechniqueGrid(poidsVideVoiture, nbChevaux, couple, nombreCylindre, cylindree, turbo, motricite, refroidissement);

            afficheFicheTechnique.setContent(ficheTechniqueElement);

            // Fermer la fenêtre actuelle
            Stage stage = (Stage) btnEnregistrerFicheTechnique.getScene().getWindow();
            stage.close();
        } catch (NumberFormatException e) {
            e.printStackTrace();
            // Gérer l'exception ici si nécessaire
        }
    }

    private GridPane createFicheTechniqueGrid(int poidsVideVoiture, int nbChevaux, int couple, int nombreCylindre, float cylindree, boolean turbo, EnumMotricite motricite, EnumRefroidissement refroidissement) {
        GridPane grid = new GridPane();
        grid.getColumnConstraints().addAll(createColumnConstraints(50), createColumnConstraints(50));
        grid.setAlignment(Pos.TOP_CENTER);
        grid.setStyle("-fx-border-color: black;");
        grid.setPadding(new Insets(5));

        addLabelToGrid(grid, "Poids à vide: " + poidsVideVoiture + " kg", 0, 0);
        addLabelToGrid(grid, "Nombre de chevaux: " + nbChevaux + " ch", 1, 0);
        addLabelToGrid(grid, "Couple: " + couple + " nm", 0, 1);
        addLabelToGrid(grid, "Nombre de cylindres: " + nombreCylindre, 1, 1);
        addLabelToGrid(grid, "Cylindrée: " + cylindree + " litre(s)", 0, 2);
        addLabelToGrid(grid, "Turbo: " + (turbo ? "Oui" : "Non"), 1, 2);
        addLabelToGrid(grid, "Motricité: " + motricite.getText(), 0, 3);
        addLabelToGrid(grid, "Refroidissement: " + refroidissement.getText(), 1, 3);

        return grid;
    }

    private ColumnConstraints createColumnConstraints(double percentWidth) {
        ColumnConstraints col = new ColumnConstraints();
        col.setPercentWidth(percentWidth);
        return col;
    }

    private void addLabelToGrid(GridPane grid, String text, int col, int row) {
        Label label = new Label(text);
        label.setAlignment(Pos.CENTER);
        label.setPadding(new Insets(5));
        grid.add(label, col, row);
    }

    @FXML
    public void onClickHistoriqueActeurElement(MouseEvent event) {
        GridPane gridpaneSource = (GridPane) event.getSource();
        String mail = extractEmailFromGridPane(gridpaneSource);
        if (mail.isEmpty()) {
            return;
        }

        btnEnregistrerActeur.setDisable(false);
        btnCreerActeur.setDisable(true);

        acteursCrees.stream()
                .filter(acteur -> acteur.getAdresseMail().equals(mail))
                .findFirst()
                .ifPresent(acteur -> {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    textFieldEmailActeur.setText(mail);
                    textFieldNaissanceActeur.setText(acteur.getDateNaissance().format(formatter));
                    textFieldNomActeur.setText(acteur.getNom());
                    textFieldPrenomActeur.setText(acteur.getPrenom());
                    textFieldTelephoneActeur.setText(String.valueOf(acteur.getNumTelephone()));
                    comboBoxPosteActeur.setValue(acteur.getPoste().getText());
                    if (acteur.getPoste() == EnumPoste.Pilote || acteur.getPoste() == EnumPoste.Copilote) {
                        textFieldNumLicenceActeur.setDisable(false);
                        textFieldNumLicenceActeur.setText(String.valueOf(acteur.getNumLicence()));
                    } else {
                        textFieldNumLicenceActeur.setDisable(true);
                        textFieldNumLicenceActeur.clear();
                    }
                    UUID idActeur = acteur.getIdActeur();
                    btnEnregistrerActeur.setOnAction(event2 -> {
                        try {
                            onEnregistrerActeurButton(event2, idActeur);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
                });

        if (hboxCreerButton.getChildren().size() == 3) {
            hboxCreerButton.getChildren().remove(0);
        }
    }

    private String extractEmailFromGridPane(GridPane gridPane) {
        for (javafx.scene.Node child : gridPane.getChildren()) {
            if (child instanceof Label) {
                String text = ((Label) child).getText();
                if (isValidEmail(text)) {
                    return text;
                }
            }
        }
        return "";
    }

    public void onEnregistrerActeurButton(ActionEvent event, UUID idActeur) throws IOException {
        if (areActeurFieldsEmpty() || isLicenceFieldInvalid()) {
            showError("Erreur, un champ est vide !");
            return;
        }

        if (!isValidEmail(textFieldEmailActeur.getText())) {
            showError("Erreur, le mail doit contenir un @ !");
            return;
        }

        acteursCrees.stream()
                .filter(acteur -> acteur.getIdActeur().equals(idActeur))
                .findFirst()
                .ifPresent(acteur -> updateActeurDetails(acteur));

        if (hboxCreerButton.getChildren().size() == 3) {
            hboxCreerButton.getChildren().remove(0);
        }
        btnEnregistrerActeur.setDisable(true);
        btnCreerActeur.setDisable(false);

        clearActeurFields();
    }

    private boolean areActeurFieldsEmpty() {
        return textFieldNomActeur.getText().isEmpty() ||
                textFieldPrenomActeur.getText().isEmpty() ||
                textFieldTelephoneActeur.getText().isEmpty() ||
                textFieldEmailActeur.getText().isEmpty() ||
                textFieldNaissanceActeur.getText().isEmpty() ||
                comboBoxPosteActeur.getValue() == null;
    }

    private boolean isLicenceFieldInvalid() {
        return (comboBoxPosteActeur.getValue().equals(EnumPoste.Pilote.getText()) ||
                comboBoxPosteActeur.getValue().equals(EnumPoste.Copilote.getText())) &&
                textFieldNumLicenceActeur.getText().isEmpty();
    }

    private void showError(String message) {
        Label erreur = new Label(message);
        erreur.setStyle("-fx-text-fill: red;");
        if (hboxCreerButton.getChildren().size() == 3) {
            hboxCreerButton.getChildren().remove(0);
        }
        hboxCreerButton.getChildren().add(0, erreur);
    }

    private void updateActeurDetails(Acteur acteur) {
        acteur.setNom(capitalizeFirstLetter(textFieldNomActeur.getText()));
        acteur.setPrenom(capitalizeFirstLetter(textFieldPrenomActeur.getText()));
        acteur.setNumTelephone(Integer.parseInt(textFieldTelephoneActeur.getText()));
        acteur.setAdresseMail(textFieldEmailActeur.getText().toLowerCase());
        acteur.setDateNaissance(parseDate(textFieldNaissanceActeur.getText()));
        acteur.setPoste(EnumPoste.fromText(comboBoxPosteActeur.getValue()));

        if (EnumPoste.fromText(comboBoxPosteActeur.getValue()) == EnumPoste.Pilote ||
                EnumPoste.fromText(comboBoxPosteActeur.getValue()) == EnumPoste.Copilote) {
            acteur.setNumLicence(EnumPoste.fromText(comboBoxPosteActeur.getValue()), Long.parseLong(textFieldNumLicenceActeur.getText()));
        }

        updateHistoriqueActeurGrid(acteur);
    }

    private void updateHistoriqueActeurGrid(Acteur acteur) {
        for (javafx.scene.Node node : vboxHistoriqueActeur.getChildren()) {
            if (node instanceof GridPane) {
                GridPane gridPane = (GridPane) node;
                if (gridPane.getChildren().stream().anyMatch(child -> child instanceof Label && ((Label) child).getText().equals(acteur.getAdresseMail()))) {
                    updateGridPaneLabels(gridPane, acteur);
                }
            }
        }
    }

    private void updateGridPaneLabels(GridPane gridPane, Acteur acteur) {
        ArrayList<String> labelValues = new ArrayList<>(Arrays.asList(
                acteur.getNom(),
                acteur.getPrenom(),
                acteur.getPoste().getText(),
                acteur.getAdresseMail()
        ));
        int i = 0;
        for (javafx.scene.Node child : gridPane.getChildren()) {
            if (child instanceof Label) {
                ((Label) child).setText(labelValues.get(i));
                i++;
            }
        }
    }

    private void clearActeurFields() {
        textFieldNumLicenceActeur.clear();
        textFieldPrenomActeur.clear();
        textFieldNomActeur.clear();
        textFieldTelephoneActeur.clear();
        textFieldEmailActeur.clear();
        textFieldNaissanceActeur.clear();
        comboBoxPosteActeur.setPromptText("Poste");
        comboBoxPosteActeur.setValue(null);
    }

    public void saisirUtilisateur() {
    }
    public void creerUtilisateur(IHM.InfosUtilisateur data) {
    }
    public void saisirEvenement() {
    }
    public void creerEvenement(IHM.InfosNouvelEvenement infos) {
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        initializeComboBoxSurface();
        initializeComboBoxPosteActeur();
    }

    private void initializeComboBoxSurface() {
        comboBoxSurface.getItems().setAll(
                EnumTypeSurface.Asphalte.getText(),
                EnumTypeSurface.Terre.getText(),
                EnumTypeSurface.Sable.getText(),
                EnumTypeSurface.Neige.getText(),
                EnumTypeSurface.Glace.getText(),
                EnumTypeSurface.Gravier.getText()
        );
    }

    private void initializeComboBoxPosteActeur() {
        comboBoxPosteActeur.getItems().setAll(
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
        boolean isPiloteOrCopilote = comboBoxPosteActeur.getValue() != null &&
                (comboBoxPosteActeur.getValue().equalsIgnoreCase(EnumPoste.Pilote.getText()) ||
                        comboBoxPosteActeur.getValue().equalsIgnoreCase(EnumPoste.Copilote.getText()));
        textFieldNumLicenceActeur.setDisable(!isPiloteOrCopilote);
        labelLicenceActeur.setDisable(!isPiloteOrCopilote);
    }

    private static String capitalizeFirstLetter(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
    }

    private static UUID extractUUID(String input) {
        // Définir le motif regex pour rechercher "id : " suivi d'un UUID
        Pattern pattern = Pattern.compile("\\b(id\\s*:\\s*)([a-f0-9]{8}-([a-f0-9]{4}-){3}[a-f0-9]{12})\\b", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(input);

        // Rechercher le motif dans la chaîne d'entrée
        if (matcher.find()) {
            // Récupérer le groupe capturé (UUID)
            return UUID.fromString(matcher.group(2)); // Le groupe 2 correspond à l'UUID capturé
        }
        return null; // Retourner null si aucun UUID n'est trouvé
    }

    private void ajouterElementSpeciale(GridPane gridPane, List<Label> labels, List<ColumnConstraints> columnConstraints) {
        gridPane.getColumnConstraints().addAll(columnConstraints);
        gridPane.setAlignment(Pos.TOP_CENTER);
        gridPane.setStyle("-fx-border-color: black;");
        gridPane.getStyleClass().add("historiqueElement");
        gridPane.setPadding(new Insets(5));
        for (int i = 0; i < labels.size(); i++) {
            Label label = labels.get(i);
            int col = i % 2; // Alternates columns between 0 and 1
            int row = i / 2; // Advances to next row after every 2 labels
            label.setAlignment(Pos.CENTER);
            label.setPadding(new Insets(5));
            gridPane.setHalignment(label, HPos.CENTER);
            gridPane.setValignment(label, VPos.CENTER);
            gridPane.add(label, col, row);
        }
    }

    private List<ColumnConstraints> createColumnConstraints() {
        return Arrays.asList(
                new ColumnConstraints() {{ setPercentWidth(50); }},
                new ColumnConstraints() {{ setPercentWidth(50); }}
        );
    }

    private <T> T findEntityById(List<T> entities, UUID id, Function<T, UUID> idExtractor) {
        return entities.stream()
                .filter(entity -> idExtractor.apply(entity).equals(id))
                .findFirst()
                .orElse(null);
    }

    private GridPane createGridPane(List<Label> labels, double col1PercentWidth, double col2PercentWidth) {
        GridPane gridPane = new GridPane();

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(col1PercentWidth);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(col2PercentWidth);

        gridPane.getColumnConstraints().addAll(col1, col2);

        gridPane.setAlignment(Pos.TOP_CENTER);
        gridPane.setStyle("-fx-border-color: black;");
        gridPane.setPadding(new Insets(5));

        for (int i = 0; i < labels.size(); i++) {
            int row = i / 2;
            int col = i % 2;
            Label label = labels.get(i);
            label.setAlignment(Pos.CENTER);
            label.setPadding(new Insets(5));
            gridPane.add(label, col, row);
        }
        return gridPane;
    }

    private boolean validateTextFields(List<TextField> textFields, HBox hbox, String errorMessage) {
        boolean allFieldsValid = true;
        for (TextField textField : textFields) {
            if (textField.getText().isEmpty()) {
                allFieldsValid = false;
                break;
            }
        }
        if (!allFieldsValid) {
            if (hbox.getChildren().size() < 3) {
                Label errorLabel = new Label(errorMessage);
                errorLabel.setStyle("-fx-text-fill: red;");
                hbox.getChildren().add(0, errorLabel);
            }
        }
        return allFieldsValid;
    }

    private void afficherNouvelleFenetre(String cheminFXML, String titre) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(cheminFXML));
        fxmlLoader.setController(this);
        Stage fenetre = new Stage();
        fenetre.setTitle(titre);
        Scene scene = new Scene(fxmlLoader.load());
        fenetre.setScene(scene);
        fenetre.show();
    }

    private void peuplerComboboxAvecActeursEcurie(ComboBox<String> comboBox, List<Acteur> acteurs) {
        comboBox.getItems().clear();
        for (Acteur acteur : acteurs) {
            if (acteur.getPoste() == EnumPoste.Personnel_Soignant || acteur.getPoste() == EnumPoste.Mecanicien) {
                comboBox.getItems().add(acteur.getNom() + " " + acteur.getPrenom() + " " + acteur.getPoste().getText() + " id : " + acteur.getIdActeur());
            }
        }
    }

    private void peuplerComboboxAvecActeursSpeciale(ComboBox<String> comboBox, List<Acteur> acteurs) {
        comboBox.getItems().clear();
        for (Acteur acteur : acteurs) {
            if (acteur.getPoste() == EnumPoste.Securite || acteur.getPoste() == EnumPoste.Commissaire_de_Course) {
                comboBox.getItems().add(acteur.getNom() + " " + acteur.getPrenom() + " " + acteur.getPoste().getText() + " id : " + acteur.getIdActeur());
            }
        }
    }

    private void peuplerComboboxAvecSpeciales(ComboBox<String> comboBox, List<Speciale> speciales) {
        comboBox.getItems().clear();
        for (Speciale speciale : speciales) {
            comboBox.getItems().add(speciale.getNom() + " id : " + speciale.getIdSpeciale());
        }
    }

    private void peuplerComboboxAvecEcuries(ComboBox<String> comboBox, List<Ecurie> ecuries) {
        comboBox.getItems().clear();
        for (Ecurie ecurie : ecuries) {
            comboBox.getItems().add(ecurie.getNom() + " id : " + ecurie.getIdEcurie());
        }
    }

    private void peuplerComboboxAvecVoitures(ComboBox<String> comboBox, List<Voiture> voitures) {
        comboBox.getItems().clear();
        for (Voiture voiture : voitures) {
            comboBox.getItems().add(voiture.getNom() + " " + voiture.getNumVoiture() + " id : " + voiture.getIdVoiture());
        }
    }

    private void peuplerComboboxAvecPilotesEtCopilotes(ComboBox<String> comboBox, List<Acteur> acteurs) {
        comboBox.getItems().clear();
        for (Acteur acteur : acteurs) {
            if (acteur.getPoste() == EnumPoste.Pilote || acteur.getPoste() == EnumPoste.Copilote) {
                comboBox.getItems().add(acteur.getNom() + " " + acteur.getPrenom() + " id : " + acteur.getIdActeur());
            }
        }
    }

    @FXML
    public void tab1Pressed() {
        //setBackDefault();
        tab1.setStyle("-fx-background-color: #ffffff; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab2.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab3.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab4.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab5.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
    }

    @FXML
    public void tab2Pressed() {
        //setBackDefault();
        tab1.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab2.setStyle("-fx-background-color: #ffffff; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab3.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab4.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab5.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
    }

    @FXML
    public void tab3Pressed() {
        //setBackDefault();
        tab1.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab2.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab3.setStyle("-fx-background-color: #ffffff; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab4.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab5.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
    }

    @FXML
    public void tab4Pressed() {
        //setBackDefault();
        tab1.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab2.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab3.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab4.setStyle("-fx-background-color: #ffffff; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab5.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
    }

    @FXML
    public void tab5Pressed() {
        //setBackDefault();
        tab1.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab2.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab3.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab4.setStyle("-fx-background-color: #f58e06; -fx-font-size: 20; -fx-padding: 10px 15px;");
        tab5.setStyle("-fx-background-color: #ffffff; -fx-font-size: 20; -fx-padding: 10px 15px;");
    }
}
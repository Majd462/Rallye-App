package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Classe représentant une spéciale dans une course.
 */
public class Speciale {
    private static Logger logger = Logger.getLogger(Speciale.class.getName());
    private UUID idSpeciale;
    private String nom;

    private LocalTime heureDebut;
    private int distance;
    private int denivele;
    private String lieuDepart;
    private String lieuArrive;

    private Rallye rallye;


    private EnumTypeSurface typeSurface;
    private HashSet<Ecurie> ecuries = new HashSet<>();
    private HashSet<Acteur> acteurs = new HashSet<>();
    private boolean isUpdating = false;


    /**
     * Constructeur de la classe Speciale.
     *
     * @param nom Le nom de la spéciale.
     * @param heureDebut L'heure de début de la spéciale.
     * @param distance La distance de la spéciale.
     * @param denivele Le dénivelé de la spéciale.
     * @param lieuDepart Le lieu de départ de la spéciale.
     * @param lieuArrive Le lieu d'arrivée de la spéciale.
     * @param typeSurface Le type de surface de la spéciale.
     * @param ecuries Les écuries participant à la spéciale.
     * @param acteurs Les acteurs de la spéciale.
     */
    public Speciale(String nom, LocalTime heureDebut, int distance, int denivele, String lieuDepart,
                    String lieuArrive, EnumTypeSurface typeSurface, HashSet<Ecurie> ecuries, HashSet<Acteur> acteurs) {
        setIdSpeciale();
        setNom(nom);
        setHeureDebut(heureDebut);
        setDistance(distance);
        setDenivele(denivele);
        setLieuDepart(lieuDepart);
        setLieuArrive(lieuArrive);
        setTypeSurface(typeSurface);
        this.ecuries = new HashSet<>();
        this.acteurs = new HashSet<>();
        for (Ecurie ecurie : ecuries) {
            addEcurie(ecurie);
        }
        for (Acteur acteur : acteurs) {
            addActeur(acteur);
        }
        logger.info("Une spéciale a été crée");
    }

    //GETTERS

    /**
     * @return L'ID de la spéciale.
     */
    public UUID getIdSpeciale() {
        return idSpeciale;
    }

    /**
     * @return Le nom de la spéciale.
     */
    public String getNom() {
        return nom;
    }

    /**
     * @return L'heure de début de la spéciale.
     */
    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    /**
     * @return La distance de la spéciale.
     */
    public int getDistance() {
        return distance;
    }

    /**
     * @return Le dénivelé de la spéciale.
     */
    public int getDenivele() {
        return denivele;
    }

    /**
     * @return Le lieu de départ de la spéciale.
     */
    public String getLieuDepart() {
        return lieuDepart;
    }

    /**
     * @return Le lieu d'arrivée de la spéciale.
     */
    public String getLieuArrive() {
        return lieuArrive;
    }

    /**
     * @return Le type de surface de la spéciale.
     */
    public EnumTypeSurface getTypeSurface() {
        return typeSurface;
    }

    /**
     * @return Les écuries participant à la spéciale.
     */
    public HashSet<Ecurie> getEcuries() {
        return new HashSet<>(ecuries);
    }

    /**
     * @return Les acteurs de la spéciale.
     */
    public HashSet<Acteur> getActeurs() {
        return new HashSet<>(acteurs);
    }

    public Rallye getRallye() {
        return rallye;
    }

    //SETTERS

    /**
     * Génère un nouvel ID pour la spéciale.
     */
    void setIdSpeciale() {
        this.idSpeciale = UUID.randomUUID();
    }

    /**
     * Définit le nom de la spéciale.
     *
     * @param nom Le nouveau nom de la spéciale.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit l'heure de début de la spéciale.
     *
     * @param heureDebut La nouvelle heure de début de la spéciale.
     */
    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    /**
     * Définit la distance de la spéciale.
     *
     * @param distance La nouvelle distance de la spéciale.
     */
    public void setDistance(int distance) {
        this.distance = distance;
    }

    /**
     * Définit le dénivelé de la spéciale.
     *
     * @param denivele Le nouveau dénivelé de la spéciale.
     */
    public void setDenivele(int denivele) {
        this.denivele = denivele;
    }

    /**
     * Définit le lieu de départ de la spéciale.
     *
     * @param lieuDepart Le nouveau lieu de départ de la spéciale.
     */
    public void setLieuDepart(String lieuDepart) {
        this.lieuDepart = lieuDepart;
    }

    /**
     * Définit le lieu d'arrivée de la spéciale.
     *
     * @param lieuArrive Le nouveau lieu d'arrivée de la spéciale.
     */
    public void setLieuArrive(String lieuArrive) {
        this.lieuArrive = lieuArrive;
    }

    /**
     * Définit le type de surface de la spéciale.
     *
     * @param typeSurface Le nouveau type de surface de la spéciale.
     */
    public void setTypeSurface(EnumTypeSurface typeSurface) {
        this.typeSurface = typeSurface;
    }

    public boolean setRallye(Rallye rallye) {
        if (this.rallye == rallye)  {
            return false;
        }

        // Prevent circular updates
        if (!isUpdating) {
            isUpdating = true;

            // Remove from current stable if exists
            if (rallye != null) {
                Rallye ancienRallye = rallye;
                rallye = null;
                ancienRallye.enleveSpeciale(this);
            }

            // Add to new stable if exists
            this.rallye = rallye;
            if (rallye != null) {
                rallye.ajouteSpeciale(this);
            }

            isUpdating = false;
        }
        return true;
    }

    /**
     * Ajoute un acteur à la spéciale.
     *
     * @param acteur L'acteur à ajouter.
     * @return true si l'acteur a été ajouté, false sinon.
     */
    public boolean addActeur(Acteur acteur) {
        if (!acteurs.contains(acteur)) {
            acteurs.add(acteur);
            acteur.addSpeciale(this);
            return true;// Établir la relation bidirectionnelle
        }
        return false;
    }

    /**
     * Ajoute une écurie à la spéciale.
     *
     * @param ecurie L'écurie à ajouter.
     * @return true si l'écurie a été ajoutée, false sinon.
     */
    public boolean addEcurie(Ecurie ecurie) {
        if (ecurie == null || ecuries.contains(ecurie)) {
            return false;
        }

        if (!isUpdating) {
            isUpdating = true;

            // Ajout réciproque
            ecuries.add(ecurie);
            if (!ecurie.getSpeciales().contains(this)) {
                ecurie.ajoutSpeciale(this); // Mise à jour réciproque
            }

            isUpdating = false;
        }
        return true;
    }

    /**
     * Supprime un acteur de la spéciale.
     *
     * @param acteur L'acteur à supprimer.
     * @return true si l'acteur a été supprimé, false sinon.
     */
    public boolean enleveActeur (Acteur acteur){
        if (acteurs.remove(acteur)) {
            return acteur.enleveSpeciale(this);  // Rompre la relation bidirectionnelle
        }
        return false;
    }

    /**
     * Supprime une écurie de la spéciale.
     *
     * @param ecurie L'écurie à supprimer.
     * @return true si l'écurie a été supprimée, false sinon.
     */
    public boolean enleveEcurie (Ecurie ecurie){
        if (ecurie == null || !ecuries.contains(ecurie)) {
            return false;
        }

        if (!isUpdating) {
            if (ecuries.size() <= 1) {
                throw new IllegalStateException("Speciale doit avoir au moins une Ecurie");
            }

            isUpdating = true;

            ecuries.remove(ecurie);
            if (ecurie.getSpeciales().contains(this)) {
                ecurie.enleveSpeciale(this); // Mise à jour réciproque
            }

            isUpdating = false;

        }
        return true;
    }
}
package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.ChronoErrorRallye;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Classe représentant un Rallye.
 */
public class Rallye implements Serializable {
    private static Logger logger = Logger.getLogger(Rallye.class.getName());
    private UUID idRallye;
    private String nom;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private HashSet<Speciale> speciales = new HashSet<>();

    private boolean isUpdating = false; // Flag pour suivre les mises à jour




    /**
     * Constructeur de la classe Rallye.
     * @param nom Le nom du rallye.
     * @param dateDebut La date de début du rallye.
     * @param dateFin La date de fin du rallye.
     * @param speciales La collection de spéciales du rallye.
     * @throws ChronoErrorRallye Si la date de fin est avant la date de début.
     */
    public Rallye(String nom, LocalDate dateDebut, LocalDate dateFin, Collection<Speciale> speciales) throws ChronoErrorRallye {
        if (dateFin.isBefore(dateDebut)) {
            throw new ChronoErrorRallye();
        }
        setIdRallye();
        setNom(nom);
        setDateDebut(dateDebut);
        setDateFin(dateFin);
        this.speciales.addAll(speciales);
        logger.info("Un rallye a été crée");
    }

    /**
     * @return L'ID du rallye.
     */
    public UUID getIdRallye() {
        return idRallye;
    }

    /**
     * Définit l'ID du rallye.
     */
    private void setIdRallye() {
        this.idRallye = UUID.randomUUID();
    }

    /**
     * @return La collection de spéciales du rallye.
     */
    public HashSet<Speciale> getSpeciales() {
        return speciales;
    }

    /**
     * @return Le nom du rallye.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom du rallye.
     * @param nom Le nouveau nom du rallye.
     * @return true si le nom a été défini, false sinon.
     */
    public boolean setNom(String nom) {
        if (nom !=null && !nom.isEmpty()) {
            this.nom = nom;
            return true;
        } else {
            return false;
        }
    }

    /**
     * @return La date de début du rallye.
     */
    public LocalDate getDateDebut() {
        return dateDebut;
    }

    /**
     * Définit la date de début du rallye.
     * @param dateDebut La nouvelle date de début du rallye.
     * @return true.
     */
    public boolean setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
        return true;
    }

    /**
     * @return La date de fin du rallye.
     */
    public LocalDate getDateFin() {
        return dateFin;
    }

    /**
     * @return La durée du rallye en jours.
     */
    public int getDuree() {
        return ((int) ChronoUnit.DAYS.between(dateDebut, dateFin));
    }

    /**
     * Définit la date de fin du rallye.
     * @param dateFin La nouvelle date de fin du rallye.
     * @return true si la date de fin a été définie, false sinon.
     */
    public boolean setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;

        if (this.dateFin !=dateFin) {
            return false;
        } else {
            return true;
        }
    }


    /**
     * Ajoute une spéciale à la collection de spéciales du rallye.
     * @param speciale La spéciale à ajouter.
     * @return true si la spéciale a été ajoutée, false sinon.
     */
    public boolean ajouteSpeciale(Speciale speciale) {
        if (speciales == null || speciales.contains(speciale)) {
            return false;
        }

        // Prevent circular updates
        if (!isUpdating) {
            isUpdating = true;

            // Vérifie si la voiture appartien à une autre écurie.
            if (speciale.getRallye() != null) {
                speciale.getRallye().enleveSpeciale(speciale);
            }

            speciales.add(speciale);
            speciale.setRallye(this);

            isUpdating = false;
        }
        return true;
    }

    /**
     * Supprime une spéciale de la collection de spéciales du rallye.
     * @param speciale La spéciale à supprimer.
     * @return true si la spéciale a été supprimée, false sinon.
     */
    public boolean enleveSpeciale(Speciale speciale) {
        if (speciale == null || !speciales.contains(speciale)) {
            return false;
        }

        // Prevent circular updates
        if (!isUpdating) {
            if (speciales.size() <= 1) {
                throw new IllegalStateException("Rallye doit avoir au moins une speciale");
            }

            isUpdating = true;

            speciales.remove(speciale);
            speciale.setRallye(null);

            isUpdating = false;
        }
        return true;
    }
}
package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.*;
import fr.uga.iut2.genevent.modele.Enum.*;


import java.util.HashSet;
import java.util.UUID;


/**
 * Classe Voiture représentant une voiture dans le modèle.
 * Chaque voiture a un identifiant unique, un nom, une fiche technique et peut appartenir à une écurie.
 */
public class Voiture {
    private UUID idVoiture;
    private String nom;

    private FicheTechnique ficheTechnique;
    private Ecurie ecurie;

    private int numVoiture;

    private boolean isUpdating = false; // Flag pour suivre les mises à jour

    private HashSet<Acteur> acteurs;

    /**
     * Constructeur de la classe Voiture.
     * @param nom Le nom de la voiture.
     */
    public Voiture(String nom,int numVoiture, EnumMotricite motricite, int poidsVide, EnumRefroidissement refroidissement,
                   float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple )
            throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        setIdVoiture();
        setNom(nom);
        setFicheTechnique(motricite, poidsVide, refroidissement, cylindree, nbChevaux, nbCylindre, turbo, couple);
        acteurs = new HashSet<>();
    }

    /**
     * Retourne l'identifiant de la voiture.
     * @return L'identifiant de la voiture.
     */
    public UUID getIdVoiture() {
        return idVoiture;
    }


    /**
     * Retourne le nom de la voiture.
     * @return Le nom de la voiture.
     */
    public String getNom() {
        return nom;
    }


    /**
     * Retourne la fiche technique de la voiture.
     * @return La fiche technique de la voiture.
     */

    public Ecurie getEcurie() {
        return ecurie;
    }

    public int getNumVoiture() {
        return numVoiture;
    }

    public FicheTechnique getFicheTechnique() {
        return ficheTechnique;
    }



    public boolean isUpdating() {
        return isUpdating;
    }

    //SETTERS


    /**
     * Définit l'identifiant de la voiture.
     */
    public void setIdVoiture() {
        this.idVoiture = UUID.randomUUID();
    }



    /**
     * Définit le nom de la voiture.
     * @param nom Le nouveau nom de la voiture.
     */
    public boolean setNom(String nom) {
        if (nom == null || nom.isEmpty()) {
            return false;
        } else {
            this.nom = nom;
            return nom.equals(getNom());
        }
    }

    public boolean setEcurie(Ecurie newEcurie)  {
        if (this.ecurie == newEcurie) {
            return false; // Pas de changement si la nouvelle écurie est la même que l'ancienne
        }

        // Marque cette voiture comme étant en cours de mise à jour
        this.isUpdating = true;
        try {
            Ecurie oldEcurie = this.ecurie;
            this.ecurie = newEcurie;

            // Mettre à jour l'ancienne écurie, si elle existe, pour retirer cette voiture
            if (oldEcurie != null) {
                oldEcurie.enleveVoiture(this);
            }

            // Mettre à jour la nouvelle écurie pour ajouter cette voiture
            if (newEcurie != null) {
                newEcurie.ajoutVoiture(this);
            }
        } finally {
            this.isUpdating = false; // Terminer la mise à jour
        }
        return true;
    }

        /**
         * Définit la fiche technique de la voiture.
         * @return Un booléen indiquant si l'opération a réussi.
         */
    private void setFicheTechnique(EnumMotricite motricite, int poidsVide, EnumRefroidissement refroidissement,
                                    float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple)
            throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {

        ficheTechnique = new FicheTechnique(motricite, poidsVide,refroidissement, cylindree,
                nbChevaux, nbCylindre, turbo, couple);


    }

    /**
     * Permet d'ajouter un acteur à la liste d'acteur
     * @param acteur
     */

    public void addActeur(Acteur acteur) {
        this.acteurs.add(acteur);
    }

    /**
     * Permet de supprimer un acteur de la liste d'acteurs
     * @param acteur
     */
    public void removeActeur(Acteur acteur) {
        this.acteurs.remove(acteur);
    }


    public HashSet<Acteur> getActeurs() {
        return new HashSet<>(acteurs);
    }
}

package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.*;
import fr.uga.iut2.genevent.modele.Enum.*;

import java.util.Objects;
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

    /**
     * Constructeur de la classe Voiture.
     * @param nom Le nom de la voiture.
     */
    public Voiture(String nom, EnumMotricite motricite, int poidsVide, EnumRefroidissement refroidissement,
                   float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple ) throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        setIdVoiture();
        setNom(nom);
        setFicheTechnique(motricite, poidsVide, refroidissement, cylindree, nbChevaux, nbCylindre, turbo, couple);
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


    public FicheTechnique getFicheTechnique() {
        return ficheTechnique;
    }


    /**
     * Définit l'identifiant de la voiture.
     */
    public void setIdVoiture() {
        this.idVoiture = UUID.randomUUID();
    }



    //SETTERS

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

    public boolean setEcurie(Ecurie nouvelleEcurie)  {
        // Garde une référence à l'ancienne écurie
        Ecurie ancienneEcurie = this.ecurie;

        // Vérification pour éviter une boucle infinie
        if (ancienneEcurie == nouvelleEcurie) {
            return true;
        }

        // Met à jour l'écurie de la voiture
        this.ecurie = nouvelleEcurie;

        // Si la voiture avait une ancienne écurie, elle doit l'enlever
        if (ancienneEcurie != null) {
            // On enlève la voiture de l'ancienne écurie sans violer les contraintes
            ancienneEcurie.enleveVoiture(this);
        }

        // Si la nouvelle écurie n'est pas null, on y ajoute cette voiture
        if (nouvelleEcurie != null && !nouvelleEcurie.getVoitures().contains(this)) {
            nouvelleEcurie.ajoutVoiture(this);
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

        ficheTechnique = new FicheTechnique(motricite, poidsVide, refroidissement, cylindree,
                nbChevaux, nbCylindre, turbo, couple);


    }
}

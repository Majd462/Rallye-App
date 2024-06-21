package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.*;
import fr.uga.iut2.genevent.modele.Enum.*;

import java.util.HashSet;

import java.util.UUID;
import java.util.logging.Logger;


/**
 * Classe Voiture représentant une voiture dans le modèle.
 * Chaque voiture a un identifiant unique, un nom, une fiche technique et peut appartenir à une écurie.
 */
public class Voiture {
    private static Logger logger = Logger.getLogger(Voiture.class.getName());
    private UUID idVoiture;
    private String nom;

    private FicheTechnique ficheTechnique;
    private Ecurie ecurie;

    private int numVoiture;

    private HashSet<Acteur> acteurs =new HashSet<>();
    private boolean isUpdating = false; // Flag pour suivre les mises à jour


    /**
     * Constructeur de la classe Voiture.
     * @param nom Le nom de la voiture.
     */
    public Voiture(String nom, int numVoiture, EnumMotricite motricite, int poidsVide, EnumRefroidissement refroidissement,
                   float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple ) throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        setIdVoiture();
        setNom(nom);
        setNumVoiture(numVoiture);
        setFicheTechnique(motricite, poidsVide, refroidissement, cylindree, nbChevaux, nbCylindre, turbo, couple);
        logger.info("Une voiture a été crée");
    }




    /**
     * Permet d'enregistrer une liste d'acteurs de la voiture (pilote et copilote)
     * @param acteurs
     */
    public void setActeurs(HashSet<Acteur> acteurs) {
        this.acteurs = acteurs;
    }

    /**
     * Permet de retourner la liste des acteurs de la voiture (pilote et copilote)
     * @return
     */
    public HashSet<Acteur> getActeurs() {
        return acteurs;
    }

    /**
     * Permet de renseigner le numéro de la voiture
     * @param numVoiture
     */
    public void setNumVoiture(int numVoiture) {
        this.numVoiture = numVoiture;
    }

    /**
     * Permet d'obtenir le num de la voiture
     * @return
     */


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

    public boolean setEcurie(Ecurie nouvelleEcurie) {
        if (ecurie == nouvelleEcurie)  {
            return false;
        }

        // Prevent circular updates
        if (!isUpdating) {
            isUpdating = true;

            // Remove from current stable if exists
            if (ecurie != null) {
                Ecurie ancienneEcurie = ecurie;
                ecurie = null;
                ancienneEcurie.enleveVoiture(this);
            }

            // Add to new stable if exists
            ecurie = nouvelleEcurie;
            if (ecurie != null) {
                ecurie.ajoutVoiture(this);
            }

            isUpdating = false;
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
        logger.info("Une fiche technique a été associer a une voiture");

    }

    /**
     * Permet d'ajouter un acteur à la liste d'acteur
     * @param acteur
     */



    public boolean addActeur(Acteur acteur) {
        if (acteur.getEcurie() != this.ecurie ) {
            return false; // Les objets doivent appartenir à la même écurie
        }
        if ((acteur.getPoste() != EnumPoste.Pilote) & (acteur.getPoste() != EnumPoste.Copilote)) {
            throw new IllegalArgumentException("Une voiture ne peut avoir que des pilotes ou copilotes");
        }

        if (acteurs.contains(acteur)) {
            return false; // L'acteur est déjà associée
        }

        acteurs.add(acteur);
        acteur.setVoiture(this);
        return true;
    }

    /**
     * Permet de supprimer un acteur de la liste d'acteurs
     * @param acteur
     */

    public boolean enleveActeur(Acteur acteur) {
        if (!acteurs.contains(acteur)) {
            return false; // L'acteur n'est pas associée.
        }

        // Vérifie qu'il reste au moins un acteur
        if (acteurs.size() <= 1) {
            throw new IllegalStateException("Voiture doit avoir au moins un acteur");
        }

        acteurs.remove(acteur);
        acteur.setVoiture(null); // Dissocie l'acteur de cette voiture
        return true;
    }


}

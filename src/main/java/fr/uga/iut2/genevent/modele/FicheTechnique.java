package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumRefroidissement;
import fr.uga.iut2.genevent.modele.Exception.*;

import java.util.UUID;
import java.util.logging.Logger;

/**
 * Classe représentant une fiche technique de voiture.
 */
public class FicheTechnique {
    private static Logger logger = Logger.getLogger(Ecurie.class.getName());
    private UUID idFicheTechnique;
    private EnumMotricite motricite;
    private int poidsVide;

    private EnumRefroidissement refroidissement;
    private float cylindree;
    private int nbChevaux;
    private int nbCylindre;
    private boolean turbo;
    private int couple;

    /**
     * Valeur de cylindrée minimale.
     */

    public static final float CYLINDREE_MIN = 1.0f;
    /**
     * Valeur de cylindrée maximale.
     */
    public static final float CYLINDREE_MAX = 8.0f;

    /**
     * Valeur de poids à vide minimale.
     */
    public static final float POIDS_VIDE_MIN = 300;

    /**
     * Valeur de poids à vide maximale.
     */
    public static final float POIDS_VIDE_MAX = 5000;

    /**
     * Valeur de nombre de chevaux minimale.
     */
    public static final float NB_CHEVAUX_MIN = 50;

    /**
     * Valeur de nombre de chevaux maximale.
     */

    public static final float NB_CHEVAUX_MAX = 1999;

    /**
     * Valeur de nombre de cylindres minimale.
     */
    public static final float NB_CYLINDRE_MIN = 3;

    /**
     * Valeur de nombre de couple minimale.
     */
    public static final float NB_CYLINDRE_MAX = 12;

    public static final float COUPLE_MIN = 200;

    /**
     * Valeur de nombre de couple maximale.
     */
    public static final float COUPLE_MAX = 1000;



        /**
         * Constructeur de la classe FicheTechnique.
         *
         * @param motricite Le type de motricité de la voiture.
         * @param poidsVide Le poids à vide de la voiture.
         * @param cylindree La cylindrée de la voiture.
         * @param nbChevaux Le nombre de chevaux de la voiture.
         * @param nbCylindre Le nombre de cylindres de la voiture.
         * @param turbo Si la voiture a un turbo ou non.
         * @param couple Le couple de la voiture.
         *
         * @throws CoupleErreurException Si le couple est invalide.
         * @throws CylindreeErreurException Si la cylindrée est invalide.
         * @throws NbChevauxErreurException Si le nombre de chevaux est invalide.
         * @throws NbCylindreException Si le nombre de cylindres est invalide.
         */
    public FicheTechnique(EnumMotricite motricite, int poidsVide, EnumRefroidissement refroidissement,
                          float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple)
            throws CoupleErreurException, CylindreeErreurException, NbChevauxErreurException, NbCylindreException, PoidsVideException {

        setIdFicheTechnique();
        setMotricite(motricite);
        setPoidsVide(poidsVide);
        setRefroidissement(refroidissement);
        setCylindree(cylindree);
        setNbChevaux(nbChevaux);
        setNbCylindre(nbCylindre);
        setTurbo(turbo);
        setCouple(couple);
        logger.info("Une fiche technique a été crée");
    }

    /**
     * Getter pour l'identifiant de la fiche technique.
     *
     * @return L'identifiant de la fiche technique.
     */
    public UUID getIdFicheTechnique() {
        return idFicheTechnique;
    }

    /**
     * Getter pour le type de motricité de la voiture.
     *
     * @return Le type de motricité de la voiture.
     */
    public EnumMotricite getMotricite() {
        return motricite;
    }

    /**
     * Getter pour le poids à vide de la voiture.
     *
     * @return Le poids à vide de la voiture.
     */
    public int getPoidsVide() {
        return poidsVide;
    }

    /**
     * Getter pour le type de refroidissement de la voiture.
     *
     * @return le type de refroidissement de la voiture.
     */
    public EnumRefroidissement getRefroidissement() {
        return refroidissement;
    }

    /**
     * Getter pour la cylindrée de la voiture.
     *
     * @return La cylindrée de la voiture.
     */
    public float getCylindree() {
        return cylindree;
    }

    /**
     * Getter pour le nombre de chevaux de la voiture.
     *
     * @return Le nombre de chevaux de la voiture.
     */
    public int getNbChevaux() {
        return nbChevaux;
    }

    /**
     * Getter pour le nombre de cylindres de la voiture.
     *
     * @return Le nombre de cylindres de la voiture.
     */
    public int getNbCylindre() {
        return nbCylindre;
    }

    /**
     * Getter pour le couple de la voiture.
     *
     * @return Le couple de la voiture.
     */
    public int getCouple() {
        return couple;
    }

    /**
     * Getter pour le turbo de la voiture.
     *
     * @return Le turbo de la voiture.
     */
    public boolean isTurbo() {
        return turbo;
    }


    /**
     * Setter pour l'identifiant de la fiche technique. Cela génère un nombre aléatoire et unique à la fiche technique
     */
    private void setIdFicheTechnique()  {
        this.idFicheTechnique = UUID.randomUUID();
    }



    /**
     * Setter pour le type de motricité de la voiture.
     *
     * @param motricite Le type de motricité de la voiture.
     */
    public void setMotricite(EnumMotricite motricite) {
        this.motricite = motricite;
    }




    /**
     * Setter pour le poids à vide de la voiture.
     *
     * @param poidsVide Le poids à vide de la voiture.
     */
    public boolean setPoidsVide(int poidsVide) throws PoidsVideException {
        if (poidsVide>= POIDS_VIDE_MIN & poidsVide <= POIDS_VIDE_MAX) {
            this.poidsVide = poidsVide;
            return true;
        } else {
            logger.warning("Une erreur lors de la saisie du poids à vide");
            throw new PoidsVideException();
        }
    }

    /**
     * Setter pour le type de refroidissement de la voiture.
     *
     * @param refroidissement le type de refroidissement de la voiture.
     */
    public void setRefroidissement(EnumRefroidissement refroidissement) {
        this.refroidissement = refroidissement;
    }

    /**
         * Setter pour la cylindrée de la voiture.
         *
         * @param cylindree La cylindrée de la voiture.
         * @throws CylindreeErreurException Si la cylindrée est invalide.
         */
    public boolean setCylindree(float cylindree) throws CylindreeErreurException {
        if (cylindree >= CYLINDREE_MIN & cylindree <= CYLINDREE_MAX) {
            this.cylindree = cylindree;
            return true;
        } else {
            logger.warning("Une erreur lors de la saisie de la cylindrée");
            throw new CylindreeErreurException();
        }
    }

    /**
     * Setter pour le nombre de chevaux de la voiture.
     *
     * @param nbChevaux Le nombre de chevaux de la voiture.
     * @throws NbChevauxErreurException Si le nombre de chevaux est invalide.
     */

    public boolean setNbChevaux(int nbChevaux) throws NbChevauxErreurException {
        if (nbChevaux >= NB_CHEVAUX_MIN & nbChevaux <= NB_CHEVAUX_MAX) {
            this.nbChevaux = nbChevaux;
            return true;
        } else {
            logger.warning("Une erreur lors de la saisie du nombre de chevaux");
            throw new NbChevauxErreurException();
        }
    }

    /**
     * Setter pour le nombre de cylindres de la voiture.
     *
     * @param nbCylindre Le nombre de cylindres de la voiture.
     * @throws NbCylindreException Si le nombre de cylindres est invalide.
     */

    public boolean setNbCylindre(int nbCylindre) throws NbCylindreException {
        if (nbCylindre >= NB_CYLINDRE_MIN & nbCylindre <= NB_CYLINDRE_MAX) {
            this.nbCylindre = nbCylindre;
            return true;
        } else {
            logger.warning("Une erreur lors de la saisie du nombre de cylindre");
            throw new NbCylindreException();
        }
    }

    /**
     * Setter pour le turbo de la voiture.
     *
     * @param turbo Le turbo de la voiture.
     */
    public void setTurbo(boolean turbo) {
        this.turbo = turbo;
    }

    /**
     * Setter pour le couple de la voiture.
     *
     * @param couple Le couple de la voiture.
     * @throws CoupleErreurException Si le couple est invalide.
     */

    public boolean setCouple(int couple) throws CoupleErreurException {
        this.couple = couple;
        if (couple <= COUPLE_MAX & couple >= COUPLE_MIN) {
            return getCouple() == couple;
        } else {
            logger.warning("Une erreur lors de la saisie du couple");
            throw new CoupleErreurException();
        }
    }

}

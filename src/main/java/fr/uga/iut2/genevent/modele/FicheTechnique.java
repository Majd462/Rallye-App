package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Exception.*;


public class FicheTechnique {

    private int idFicheTechnique;

    private EnumMotricite motricite;

    private int poidsVide;

    private float cylindree;

    private int nbChevaux;

    private int nbCylindre;

    private boolean turbo;

    private int couple;

    public static final float CYLINDREE_MIN = 1.0f;

    public static final float CYLINDREE_MAX = 8.0f;

    public static final float POIDS_VIDE_MIN = 300;

    public static final float POIDS_VIDE_MAX = 5000;


    public static final float NB_CHEVAUX_MIN = 50;

    public static final float NB_CHEVAUX_MAX = 1999;

    public static final float NB_CYLINDRE_MIN = 3;

    public static final float NB_CYLINDRE_MAX = 12;

    public static final float COUPLE_MIN = 200;

    public static final float COUPLE_MAX = 1000;




    public FicheTechnique(EnumMotricite motricite, int poidsVide,
                          float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple)
            throws CoupleErreurException, CylindreeErreurException, NbChevauxErreurException, NbCylindreException, PoidsVideException {

        setIdFicheTechnique(1);
        setMotricite(motricite);
        setPoidsVide(poidsVide);
        setCylindree(cylindree);
        setNbChevaux(nbChevaux);
        setNbCylindre(nbCylindre);
        setTurbo(turbo);
        setCouple(couple);
    }

    public int getIdFicheTechnique() {
        return idFicheTechnique;
    }

    public EnumMotricite getMotricite() {
        return motricite;
    }


    public int getPoidsVide() {
        return poidsVide;
    }

    public float getCylindree() {
        return cylindree;
    }

    public int getNbChevaux() {
        return nbChevaux;
    }

    public int getNbCylindre() {
        return nbCylindre;
    }

    public int getCouple() {
        return couple;
    }

    public boolean isTurbo() {
        return turbo;
    }


    private boolean setIdFicheTechnique(int idFicheTechnique) {
        this.idFicheTechnique = idFicheTechnique;
        return true;
    }

    public boolean setMotricite(EnumMotricite motricite) {
        this.motricite = motricite;
        return true;
    }

    public boolean setPoidsVide(int poidsVide) throws PoidsVideException {
        if (poidsVide>= POIDS_VIDE_MIN | poidsVide <= POIDS_VIDE_MAX) {
            this.cylindree = cylindree;
            return true;
        } else {
            throw new PoidsVideException();
        }
    }

    public boolean setCylindree(float cylindree) throws CylindreeErreurException {
        if (cylindree >= CYLINDREE_MIN | cylindree <= CYLINDREE_MAX) {
            this.cylindree = cylindree;
            return true;
        } else {
            throw new CylindreeErreurException();
        }
    }

    public boolean setNbChevaux(int nbChevaux) throws NbChevauxErreurException {
        if (nbChevaux >= NB_CHEVAUX_MIN & nbChevaux <= NB_CHEVAUX_MAX) {
            this.nbChevaux = nbChevaux;
            return true;
        } else {
            throw new NbChevauxErreurException();
        }

    }

    public boolean setNbCylindre(int nbCylindre) throws NbCylindreException {
        if (nbCylindre >= NB_CYLINDRE_MIN & nbCylindre <= NB_CYLINDRE_MAX) {
            this.nbCylindre = nbCylindre;
            return true;
        } else {
            throw new NbCylindreException(nbCylindre);
        }
    }

    public boolean setTurbo(boolean turbo) {
        this.turbo = turbo;
        return true;
    }

    public boolean setCouple(int couple) throws CoupleErreurException {
        this.couple = couple;
        if (couple <= COUPLE_MAX & couple >= COUPLE_MIN) {
            return getCouple() == couple;
        } else {
            throw new CoupleErreurException();
        }
    }

}

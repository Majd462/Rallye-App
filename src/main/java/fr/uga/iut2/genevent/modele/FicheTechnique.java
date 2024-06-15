package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Exception.*;


public class FicheTechnique {

    private int idFicheTechnique;

    private EnumMotricite motricite;

    private int poidsVide;

    private int tailleReservoire;

    private float cylindree;

    private int nbChevaux;

    private int nbCylindre;

    private boolean turbo;

    private int couple;

    private Voiture voiture;


    public FicheTechnique(int idFicheTechnique, EnumMotricite motricite, int poidsVide, int tailleReservoire,
                          float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple, Voiture voiture)
            throws CoupleErreurException, CylindreeErreurException, NbChevauxErreurException, NbCylindreException {

        setIdFicheTechnique(idFicheTechnique);
        setMotricite(motricite);
        setPoidsVide(poidsVide);
        setTailleReservoire(tailleReservoire);
        setCylindree(cylindree);
        setNbChevaux(nbChevaux);
        setNbCylindre(nbCylindre);
        setTurbo(turbo);
        setCouple(couple);
        setVoiture(voiture);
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

    public int getTailleReservoire() {
        return tailleReservoire;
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

    public Voiture getVoiture() {
        return voiture;
    }

    private boolean setIdFicheTechnique(int idFicheTechnique) {
        this.idFicheTechnique = idFicheTechnique;
        return getIdFicheTechnique() == poidsVide;
    }

    public boolean setMotricite(EnumMotricite motricite) {
        this.motricite = motricite;
        return getMotricite() ==motricite;
    }

    public boolean setPoidsVide(int poidsVide) {
        this.poidsVide = poidsVide;
        return getPoidsVide() == poidsVide;
    }

    public boolean setTailleReservoire(int tailleReservoire) {
        this.tailleReservoire = tailleReservoire;
        return getTailleReservoire() == tailleReservoire;

    }

    public boolean setCylindree(float cylindree) throws CylindreeErreurException {
        if (cylindree <1.0 | cylindree >8) {
            this.cylindree = cylindree;
            return getCylindree() == cylindree;
        } else {
            throw new CylindreeErreurException(cylindree);
        }
    }

    public boolean setNbChevaux(int nbChevaux) throws NbChevauxErreurException {
        if (nbChevaux >=50 & nbChevaux <= 1999) {
            this.nbChevaux = nbChevaux;
            return getNbChevaux() == nbChevaux;
        } else {
            throw new NbChevauxErreurException(nbChevaux);
        }

    }

    public boolean setNbCylindre(int nbCylindre) throws NbCylindreException {
        if (nbCylindre >= 3 & nbCylindre <= 12) {
            this.nbCylindre = nbCylindre;
            return getNbCylindre() == cylindree;
        } else {
            throw new NbCylindreException(nbCylindre);
        }
    }

    public boolean setTurbo(boolean turbo) {
        this.turbo = turbo;
        return isTurbo() == turbo;
    }

    public boolean setCouple(int couple) throws CoupleErreurException {
        this.couple = couple;
        if (couple <= 1000 & couple >= 200) {
            return getCouple() == couple;
        } else {
            throw new CoupleErreurException(couple);
        }
    }

    public boolean setVoiture(Voiture voiture) {
        this.voiture = voiture;

        return getVoiture() == voiture;
    }
}

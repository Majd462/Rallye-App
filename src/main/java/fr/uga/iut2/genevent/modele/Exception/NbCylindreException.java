package fr.uga.iut2.genevent.modele.Exception;

public class NbCylindreException extends Exception{

    private int nbCylindre;

    public NbCylindreException(int nbCylindre) {
        this.nbCylindre = nbCylindre;
    }

    public int getNbCylindre() {
        return nbCylindre;
    }
}

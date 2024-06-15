package fr.uga.iut2.genevent.modele.Exception;

public class NbChevauxErreurException extends Exception{

    private int nbChevaux;

    public NbChevauxErreurException(int nbChevaux) {
        this.nbChevaux = nbChevaux;
    }

    public int getNbChevaux() {
        return nbChevaux;
    }

}

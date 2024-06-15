package fr.uga.iut2.genevent.modele.Exception;

public class CoupleErreurException extends Exception{

    private int coupleActuel;

    public CoupleErreurException(int coupleValErreur) {
        this.coupleActuel = coupleValErreur;
    }

    public int getCoupleActuel() {
        return coupleActuel;
    }
}

package fr.uga.iut2.genevent.modele.Exception;

public class CylindreeErreurException extends Exception{

    private float cylindreeActuel;

    public CylindreeErreurException(float cylindreeActuel) {
        this.cylindreeActuel = cylindreeActuel;
    }

    public float getCylindreeActuel() {
        return cylindreeActuel;
    }
}

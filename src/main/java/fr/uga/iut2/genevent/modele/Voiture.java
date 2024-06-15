package fr.uga.iut2.genevent.modele;

public class Voiture {

    private int idVoiture;

    private int nom;

    private FicheTechnique ficheTechnique;

    private Ecurie ecurie;

    public Voiture(int idVoiture, int nom, FicheTechnique ficheTechnique) {
        setIdVoiture(idVoiture);
        setNom(nom);
        setFicheTechnique(ficheTechnique);
    }

    public int getIdVoiture() {
        return idVoiture;
    }

    public int getNom() {
        return nom;
    }

    public FicheTechnique getFicheTechnique() {
        return ficheTechnique;
    }

    public void setIdVoiture(int idVoiture) {
        this.idVoiture = idVoiture;
    }

    public void setNom(int nom) {
        this.nom = nom;
    }

    public void setFicheTechnique(FicheTechnique ficheTechnique) {
        this.ficheTechnique = ficheTechnique;
    }
}

package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.AutreElementRelationPresentException;

public class Voiture {

    private int idVoiture;

    private int nom;

    private FicheTechnique ficheTechnique;

    private Ecurie ecurie;

    public Voiture(int idVoiture, int nom, FicheTechnique ficheTechnique) throws AutreElementRelationPresentException {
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

    public boolean setFicheTechnique(FicheTechnique ficheTechnique) throws AutreElementRelationPresentException {
        //Si valeur ficheTechnique en parametre est null
        if (ficheTechnique == null) {
            this.ficheTechnique = ficheTechnique;

            return getFicheTechnique() == ficheTechnique;
        }

        //Si ficheTechnique à redéfinir est déja défini, alors lancer exception AutreElementRelationPresentException (Deja present)
        if (this.ficheTechnique ==ficheTechnique) {
            throw new AutreElementRelationPresentException(this.getClass(),"ficheTechnique", "voiture");
        } else {
            //Sinon, redéfinion attribut ficheTechnique
            if (this.ficheTechnique != null) {
                this.ficheTechnique.setVoiture(null);
            }
            this.ficheTechnique = ficheTechnique;
        }



        boolean resAjout = false;
        try {
            resAjout = ficheTechnique.setVoiture(this);
        } catch (AutreElementRelationPresentException e) {
            //Si cet objet deja present dans l'autre objet
            if (e.getObjetPresent().equals(FicheTechnique.class) & e.getRolesCorrespondantPresent().equals("voiture") & e.getRolesActuelsPresent().equals("ficheTechnique")) {
                System.out.println("Message");
                //Interruption
                return false;
            }
        }

        return (getFicheTechnique() == ficheTechnique)  & resAjout;
    }
}

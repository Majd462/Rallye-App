package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.AutreElementRelationPresentException;
import java.util.UUID;

/**
 * Classe Voiture représentant une voiture dans le modèle.
 * Chaque voiture a un identifiant unique, un nom, une fiche technique et peut appartenir à une écurie.
 */
public class Voiture {
    private UUID idVoiture;
    private String nom;
    private FicheTechnique ficheTechnique;
    private Ecurie ecurie;

    /**
     * Constructeur de la classe Voiture.
     * @param nom Le nom de la voiture.
     * @param ficheTechnique La fiche technique de la voiture.
     * @throws AutreElementRelationPresentException Si une autre relation est déjà présente.
     */
    public Voiture(String nom, FicheTechnique ficheTechnique) throws AutreElementRelationPresentException {
        setIdVoiture();
        setNom(nom);
        setFicheTechnique(ficheTechnique);
    }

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
    public FicheTechnique getFicheTechnique() {
        return ficheTechnique;
    }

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
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit la fiche technique de la voiture.
     * @param ficheTechnique La nouvelle fiche technique de la voiture.
     * @throws AutreElementRelationPresentException Si une autre relation est déjà présente.
     * @return Un booléen indiquant si l'opération a réussi.
     */
    public boolean setFicheTechnique(FicheTechnique ficheTechnique) throws AutreElementRelationPresentException {
        //Si valeur ficheTechnique en parametre est null
        if (ficheTechnique == null) {
            return false;
        }

        //Si ficheTechnique à redéfinir est déja défini, alors lancer exception AutreElementRelationPresentException (Deja present)
        if (this.ficheTechnique == ficheTechnique) {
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
            if (e.getObjetPresent().equals(FicheTechnique.class) && e.getRolesCorrespondantPresent().equals("voiture") && e.getRolesActuelsPresent().equals("ficheTechnique")) {
                System.out.println("Message");
                //Interruption
                return false;
            }
        }

        return (getFicheTechnique() == ficheTechnique) && resAjout;
    }
}

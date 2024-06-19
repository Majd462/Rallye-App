package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Exception.*;

import java.util.Objects;
import java.util.UUID;

public class Voiture {

    private UUID idVoiture;

    private String nom;

    private FicheTechnique ficheTechnique;

    private Ecurie ecurie;

    public Voiture(String nom, EnumMotricite motricite, int poidsVide,
                   float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple ) throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        setNom(nom);
        setFicheTechnique(motricite, poidsVide,  cylindree, nbChevaux, nbCylindre, turbo, couple);
    }

    public UUID getIdVoiture() {
        return idVoiture;
    }

    public String getNom() {
        return nom;
    }

    public Ecurie getEcurie() {
        return ecurie;
    }

    public FicheTechnique getFicheTechnique() {
        return ficheTechnique;
    }


    //SETTERS

    public boolean setIdVoiture() {
        idVoiture = UUID.randomUUID();
        return true;
    }

    public boolean setNom(String nom) {
        if (nom == null || nom.isEmpty()) {
            return false;
        } else {
            this.nom = nom;
            return Objects.equals(getNom(), nom);
        }
    }

    public boolean setEcurie(Ecurie nouvelleEcurie)  {
        // Garde une référence à l'ancienne écurie
        Ecurie ancienneEcurie = this.ecurie;

        // Vérification pour éviter une boucle infinie
        if (ancienneEcurie == nouvelleEcurie) {
            return true;
        }

        // Met à jour l'écurie de la voiture
        this.ecurie = nouvelleEcurie;

        // Si la voiture avait une ancienne écurie, elle doit l'enlever
        if (ancienneEcurie != null) {
            // On enlève la voiture de l'ancienne écurie sans violer les contraintes
            ancienneEcurie.enleveVoiture(this);
        }

        // Si la nouvelle écurie n'est pas null, on y ajoute cette voiture
        if (nouvelleEcurie != null && !nouvelleEcurie.getVoitures().contains(this)) {
            nouvelleEcurie.ajoutVoiture(this);
        }

        return true;
    }

    private void setFicheTechnique(EnumMotricite motricite, int poidsVide,
                                    float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple)
            throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {

        ficheTechnique = new FicheTechnique(motricite, poidsVide, cylindree,
                nbChevaux, nbCylindre, turbo, couple);


    }
}

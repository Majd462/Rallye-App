package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.AucunActeursDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AucuneSpecialesDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AucuneVoituresDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AutreElementRelationPresentException;

import java.util.HashSet;
import java.util.Objects;

public class Ecurie {

    private int idEcurie;

    private String nom;

    private HashSet<Speciale> speciales;

    private HashSet<Acteur> acteurs;

    private HashSet<Voiture> voitures = new HashSet<>();

    public Ecurie(int idEcurie, String nom, HashSet<Speciale> speciales, HashSet<Voiture> voitures, HashSet<Acteur> acteurs) throws AucuneSpecialesDansEcurie, AucuneVoituresDansEcurie, AucunActeursDansEcurie {
        setNom(nom);
        //Gestion speciales
        if (speciales.isEmpty()) {
            throw new AucuneSpecialesDansEcurie();
        }
        this.speciales = new HashSet<>(speciales);
        //Gestion voitures
        if (voitures.isEmpty()) {
            throw new AucuneVoituresDansEcurie();
        }
        for (Voiture voiture : voitures) {
            ajoutVoiture(voiture);

        }
        //Gestion acteurs
        if (acteurs.isEmpty()) {
            throw new AucunActeursDansEcurie();
        }
        this.acteurs = new HashSet<>(acteurs);
        for (Acteur acteur : acteurs) {
            ajoutActeur(acteur);
        }
        setIdEcurie(idEcurie);


    }

    public int getIdEcurie() {
        return idEcurie;
    }

    public String getNom() {
        return nom;
    }



    public HashSet<Speciale> getSpeciales() {
        return new HashSet<>(speciales);
    }

    public HashSet<Acteur> getActeurs() {
        return new HashSet<>(acteurs);
    }

    public HashSet<Voiture> getVoitures() {
        return new HashSet<>(voitures);
    }


    private boolean setIdEcurie(int idEcurie) {
        this.idEcurie = idEcurie;
        return getIdEcurie() == idEcurie;
    }

    public boolean setNom(String nom) {
        this.nom = nom;
        return Objects.equals(getNom(), nom);
    }



    public boolean ajoutVoiture(Voiture voiture)  {
        if (voiture == null) {
            throw new IllegalArgumentException("La voiture ne peut pas être null.");
        }

        if (!voitures.contains(voiture)) {
            // Si la voiture est déjà dans une autre écurie
            if (voiture.getEcurie() != null && voiture.getEcurie() != this) {
                // Enlève la voiture de son ancienne écurie
                voiture.getEcurie().enleveVoiture(voiture);
            }

            // Ajoute la voiture à cette écurie
            voitures.add(voiture);

            // Met à jour l'écurie de la voiture
            if (voiture.getEcurie() != this) {
                voiture.setEcurie(this);
            }
        }
        return (voitures.contains(voiture) && (voiture.getEcurie() == this));
    }

    public boolean enleveVoiture(Voiture voiture)  {
        if (voitures.size() > 1 && voitures.remove(voiture)) {
            // Désassocie la voiture de cette écurie
            if (voiture.getEcurie() == this) {
                voiture.setEcurie(null);
            }
        } else if (voitures.size() == 1) {
            throw new IllegalStateException("L'écurie doit contenir au moins une voiture.");
        }


        return true;
    }


    public boolean ajoutActeur(Acteur acteur) {
        acteur.setEcurie(this);
        return acteurs.add(acteur);
    }

    public boolean enleveActeur(Acteur acteur) {
        acteur.setEcurie(null);
        return acteurs.remove(acteur);
    }




}

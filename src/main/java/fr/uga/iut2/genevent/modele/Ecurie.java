package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.AucunActeursDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AucuneSpecialesDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AucuneVoituresDansEcurie;

import java.util.HashSet;
import java.util.Objects;

public class Ecurie {

    private int idEcurie;

    private String nom;

    private HashSet<Speciale> speciales;

    private HashSet<Acteur> acteurs;

    private HashSet<Voiture> voitures;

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
        this.voitures = new HashSet<>(voitures);
        //Gestion acteurs
        if (acteurs.isEmpty()) {
            throw new AucunActeursDansEcurie();
        }
        this.acteurs = new HashSet<>(acteurs);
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



    public boolean ajoutVoiture(Voiture voiture) {
        return voitures.add(voiture);
    }

    public boolean enleveVoiture(Voiture voiture) {
        return voitures.remove(voiture);
    }

    public boolean ajoutActeur(Acteur acteur) {
        return acteurs.add(acteur);
    }

    public boolean enleveActeur(Acteur acteur) {
        return acteurs.remove(acteur);
    }




}

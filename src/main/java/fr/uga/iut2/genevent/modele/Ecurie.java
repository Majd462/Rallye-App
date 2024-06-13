package fr.uga.iut2.genevent.modele;

import java.util.HashSet;

public class Ecurie {

    private int idEcurie;

    private String nom;

    private HashSet<Speciale> speciales;

    private HashSet<Acteur> acteurs;

    private HashSet<Voiture> voitures;

    public Ecurie(int idEcurie, String nom, HashSet<Speciale> speciales, HashSet<Voiture> voitures, HashSet<Acteur> acteurs) {
        setIdEcurie(idEcurie);
        setNom(nom);
        this.speciales = new HashSet<>(speciales);
        this.voitures = new HashSet<>(voitures);
        this.acteurs = new HashSet<>(acteurs);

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


    public void setIdEcurie(int idEcurie) {
        this.idEcurie = idEcurie;
    }

    public void setNom(String nom) {
        this.nom = nom;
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

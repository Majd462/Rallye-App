package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;

import java.sql.Time;
import java.util.HashSet;

public class Speciale {

    private int idSpeciale;

    private String nom;

    private Time heureDebut;

    private int distance;

    private int denivele;

    private String lieuDepart;

    private String lieuArrive;

    private EnumTypeSurface typeSurface;

    private HashSet<Ecurie> ecuries;

    private HashSet<Acteur> acteurs;

    public Speciale(int idSpeciale, String nom, Time heureDebut, int distance, int denivele, String lieuDepart,
                    String lieuArrive, EnumTypeSurface typeSurface, HashSet<Ecurie> ecuries, HashSet<Acteur> acteurs) {
        setIdSpeciale(idSpeciale);
        setNom(nom);
        setHeureDebut(heureDebut);
        setDistance(distance);
        setDenivele(denivele);
        setLieuDepart(lieuDepart);
        setLieuArrive(lieuArrive);
        setTypeSurface(typeSurface);
        this.ecuries = new HashSet<>(ecuries);
        this.acteurs = new HashSet<>(acteurs);
    }

    //GETTERS


    public int getIdSpeciale() {
        return idSpeciale;
    }

    public String getNom() {
        return nom;
    }

    public Time getHeureDebut() {
        return heureDebut;
    }

    public int getDistance() {
        return distance;
    }

    public int getDenivele() {
        return denivele;
    }

    public String getLieuDepart() {
        return lieuDepart;
    }

    public String getLieuArrive() {
        return lieuArrive;
    }

    public EnumTypeSurface getTypeSurface() {
        return typeSurface;
    }

    public HashSet<Ecurie> getEcuries() {
        return new HashSet<>(ecuries);
    }

    public HashSet<Acteur> getActeurs() {
        return new HashSet<>(acteurs);
    }

    //SETTERS

    private void setIdSpeciale(int idSpeciale) {
        this.idSpeciale = idSpeciale;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setHeureDebut(Time heureDebut) {
        this.heureDebut = heureDebut;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public void setDenivele(int denivele) {
        this.denivele = denivele;
    }

    public void setLieuDepart(String lieuDepart) {
        this.lieuDepart = lieuDepart;
    }

    public void setLieuArrive(String lieuArrive) {
        this.lieuArrive = lieuArrive;
    }

    public void setTypeSurface(EnumTypeSurface typeSurface) {
        this.typeSurface = typeSurface;
    }

    public boolean addActeur(Acteur acteur) {
        return acteurs.add(acteur);
    }

    public boolean addEcurie(Ecurie ecurie) {
        return ecuries.add(ecurie);
    }

    public boolean enleveActeur(Acteur acteur) {
        return acteurs.remove(acteur);
    }

    public boolean enleveEcurie(Ecurie ecurie) {
        return ecuries.remove(ecurie);
    }




}

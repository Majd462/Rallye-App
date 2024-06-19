package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;

public class Acteur {

    private int idActeur;

    private String nom;

    private String prenom;

    private long numTelephone;

    private String adresseMail;

    private LocalDate dateNaissance;

    private HashSet<Speciale> speciales;

    private Ecurie ecurie;

    private EnumPoste poste;

    public int getIdActeur() {
        return idActeur;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return Period.between(dateNaissance,LocalDate.now()).getYears();
    }

    public long getNumTelephone() {
        return numTelephone;
    }

    public String getAdresseMail() {
        return adresseMail;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public HashSet<Speciale> getSpeciales() {
        return new HashSet<>(speciales);
    }

    public EnumPoste getPoste() {
        return poste;
    }

    public Ecurie getEcurie() {
        return ecurie;
    }

    private void setIdActeur(int idActeur) {
        this.idActeur = idActeur;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNumTelephone(long numTelephone) {
        this.numTelephone = numTelephone;
    }

    public void setAdresseMail(String adresseMail) {
        this.adresseMail = adresseMail;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setEcurie(Ecurie ecurie) {
        this.ecurie = ecurie;
    }

    public void setPoste(EnumPoste poste) {
        this.poste = poste;
    }

    public void addSpeciale(Speciale speciale) {
        this.speciales.add(speciale);
    }

    public void enleveSpeciale(Speciale speciale) {
        this.speciales.remove(speciale);
    }
}

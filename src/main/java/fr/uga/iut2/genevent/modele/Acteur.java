package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;

/**
 * Classe représentant un acteur.
 */
public class Acteur {

    // Déclaration des variables primitives
    private int idActeur;
    private String nom;
    private String prenom;
    private long numTelephone;
    private String adresseMail;

    // Déclaration d'objet
    private LocalDate dateNaissance;
    private HashSet<Speciale> speciales;
    private Ecurie ecurie;
    private EnumPoste poste;

    /**
     * Constructeur pour la classe Acteur.
     *
     * @param idActeur L'identifiant de l'acteur.
     * @param nom Le nom de l'acteur.
     * @param prenom Le prénom de l'acteur.
     * @param numTelephone Le numéro de téléphone de l'acteur.
     * @param adresseMail L'adresse mail de l'acteur.
     * @param dateNaissance La date de naissance de l'acteur.
     */
    public Acteur(int idActeur, String nom, String prenom, long numTelephone, String adresseMail, LocalDate dateNaissance) {
        setIdActeur(idActeur);
        setNom(nom);
        setPrenom(prenom);
        setNumTelephone(numTelephone);
        setAdresseMail(adresseMail);
        setDateNaissance(dateNaissance);
    }

    /**
     * Récupère l'identifiant de l'acteur.
     *
     * @return L'identifiant de l'acteur.
     */
    public int getIdActeur() {
        return idActeur;
    }

    /**
     * Récupère le nom de l'acteur.
     *
     * @return Le nom de l'acteur.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Récupère le prénom de l'acteur.
     *
     * @return Le prénom de l'acteur.
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Récupère l'âge de l'acteur.
     *
     * @return L'âge de l'acteur.
     */
    public int getAge() {
        return Period.between(dateNaissance,LocalDate.now()).getYears();
    }

    /**
     * Récupère le numéro de téléphone de l'acteur.
     *
     * @return Le numéro de téléphone de l'acteur.
     */
    public long getNumTelephone() {
        return numTelephone;
    }

    /**
     * Récupère l'adresse mail de l'acteur.
     *
     * @return L'adresse mail de l'acteur.
     */
    public String getAdresseMail() {
        return adresseMail;
    }

    /**
     * Récupère la date de naissance de l'acteur.
     *
     * @return La date de naissance de l'acteur.
     */
    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    /**
     * Récupère les spéciales de l'acteur.
     *
     * @return Les spéciales de l'acteur.
     */
    public HashSet<Speciale> getSpeciales() {
        return new HashSet<>(speciales);
    }

    /**
     * Récupère le poste de l'acteur.
     *
     * @return Le poste de l'acteur.
     */
    public EnumPoste getPoste() {
        return poste;
    }

    /**
     * Récupère l'écurie de l'acteur.
     *
     * @return L'écurie de l'acteur.
     */
    public Ecurie getEcurie() {
        return ecurie;
    }

    /**
     * Définit l'identifiant de l'acteur.
     *
     * @param idActeur Le nouvel identifiant de l'acteur.
     */
    private void setIdActeur(int idActeur) {
        this.idActeur = idActeur;
    }

    /**
     * Définit le nom de l'acteur.
     *
     * @param nom Le nouveau nom de l'acteur.
     * @throws IllegalArgumentException Si le nom est vide ou null.
     */
    public void setNom(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide ou null");
        }
        this.nom = nom.substring(0, 1).toUpperCase() + nom.substring(1).toLowerCase();
    }

    /**
     * Définit le prénom de l'acteur.
     *
     * @param prenom Le nouveau prénom de l'acteur.
     * @throws IllegalArgumentException Si le prénom est vide ou null.
     */
    public void setPrenom(String prenom) {
        if (prenom == null || prenom.isEmpty()) {
            throw new IllegalArgumentException("Le prénom ne peut pas être vide ou null");
        }
        this.prenom = prenom.substring(0, 1).toUpperCase() + prenom.substring(1).toLowerCase();
    }

    /**
     * Définit le numéro de téléphone de l'acteur.
     *
     * @param numTelephone Le nouveau numéro de téléphone de l'acteur.
     */
    public void setNumTelephone(long numTelephone) {
        this.numTelephone = numTelephone;
    }

    /**
     * Définit l'adresse mail de l'acteur.
     *
     * @param adresseMail La nouvelle adresse mail de l'acteur.
     */
    public void setAdresseMail(String adresseMail) {
        if (adresseMail == null || !adresseMail.contains("@")) {
            throw new IllegalArgumentException("L'adresse mail doit contenir un '@'");
        }
        this.adresseMail = adresseMail;
    }

    /**
     * Définit la date de naissance de l'acteur.
     *
     * @param dateNaissance La nouvelle date de naissance de l'acteur.
     */
    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    /**
     * Définit le poste de l'acteur.
     *
     * @param poste Le nouveau poste de l'acteur.
     */
    public void setPoste(EnumPoste poste) {
        this.poste = poste;
    }

    /**
     * Ajoute une spéciale à l'acteur.
     *
     * @param speciale La spéciale à ajouter.
     */
    public void addSpeciale(Speciale speciale) {
        this.speciales.add(speciale);
    }

    /**
     * Enlève une spéciale de l'acteur.
     *
     * @param speciale La spéciale à enlever.
     */
    public void enleveSpeciale(Speciale speciale) {
        this.speciales.remove(speciale);
    }
}
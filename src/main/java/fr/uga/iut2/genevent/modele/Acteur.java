package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.UUID;

/**
 * Classe représentant un acteur.
 */
public class Acteur {

    // Déclaration des variables primitives
    private UUID idActeur;
    private String nom;
    private String prenom;
    private long numTelephone;
    private String adresseMail;
    private Long numLicence; //dans le cas ou l'acteur est un pilote ou un copilote

    // Déclaration d'objet
    private LocalDate dateNaissance;
    private HashSet<Speciale> speciales;
    private Ecurie ecurie;
    private EnumPoste poste;

    /**
     * Constructeur pour la classe Acteur (dans le cas ou c'est un pilote/copilote).
     *
     * @param nom Le nom de l'acteur.
     * @param prenom Le prénom de l'acteur.
     * @param numTelephone Le numéro de téléphone de l'acteur.
     * @param adresseMail L'adresse mail de l'acteur.
     * @param dateNaissance La date de naissance de l'acteur.
     * @param numLicence Le numéro de licence du pilote/copilote
     */
    public Acteur(String nom, String prenom, long numTelephone, String adresseMail, EnumPoste poste, LocalDate dateNaissance, long numLicence) {
        setIdActeur();
        setNom(nom);
        setPrenom(prenom);
        setNumTelephone(numTelephone);
        setPoste(poste);
        setAdresseMail(adresseMail);
        setDateNaissance(dateNaissance);
        setNumLicence(poste, numLicence);
    }

    /**
     * Constructeur pour la classe Acteur (dans le cas ou c'est un pilote/copilote).
     *
     * @param nom Le nom de l'acteur.
     * @param prenom Le prénom de l'acteur.
     * @param numTelephone Le numéro de téléphone de l'acteur.
     * @param adresseMail L'adresse mail de l'acteur.
     * @param dateNaissance La date de naissance de l'acteur.
     */
    public Acteur(String nom, String prenom, long numTelephone, String adresseMail, EnumPoste poste, LocalDate dateNaissance) {
        setIdActeur();
        setNom(nom);
        setPrenom(prenom);
        setNumTelephone(numTelephone);
        setPoste(poste);
        setAdresseMail(adresseMail);
        setDateNaissance(dateNaissance);
    }

    /**
     * Récupère l'identifiant de l'acteur.
     *
     * @return L'identifiant de l'acteur.
     */
    public UUID getIdActeur() {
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
     * Récupère  le numéro de licence d'un acteur dans le cas ou c'est un pilote/copilote
     * 
     * @return
     */

    public Long getNumLicence() {
        if (poste == EnumPoste.Pilote  | poste  == EnumPoste.Copilote  ) {
            return numLicence;
        }else {
            return null;
        }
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
     */
    void setIdActeur() {
        this.idActeur = UUID.randomUUID();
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


    public void setEcurie(Ecurie ecurie) {
        this.ecurie = ecurie;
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
     * Définit le numéro de licence du pilote ou copilote, met null si se n'est ni un pilote ou un copilote etant donné qu'il n'ont pas de licence
     *
     * @param numLicence
     * @param poste
     */
    public void setNumLicence(EnumPoste poste, Long numLicence) {
        if (poste == EnumPoste.Pilote | poste == EnumPoste.Copilote) {
            this.numLicence = numLicence;
        }else {
            this.numLicence = null;
        }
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
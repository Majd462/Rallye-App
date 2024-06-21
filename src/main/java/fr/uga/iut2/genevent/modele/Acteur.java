package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumPoste;

import java.time.LocalDate;

import java.util.HashSet;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Classe représentant un acteur.
 */
public class Acteur {

    private static Logger logger = Logger.getLogger(Acteur.class.getName());

    // Déclaration d'objet

    private UUID idActeur; //Identifiant unique de l'acteur
    private String nom; //Nom de l'acteur
    private String prenom; //Prénom de l'acteur
    private long numTelephone; //Numéro de téléphone de l'acteur
    private String adresseMail; // Adresse mail de l'acteur


    private Long numLicence; //Dans le cas ou l'acteur est un pilote ou un copilote
    private boolean isUpdating = false; // Flag pour suivre les mises à jour


    // Déclaration d'objet
    private Voiture voiture;
    private LocalDate dateNaissance;
    private HashSet<Speciale> speciales = new HashSet<>();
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
        logger.info("un pilote/copilote est crée");
    }

    /**
     * Constructeur pour la classe Acteur.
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
        logger.info("un acteur est crée (autre que pilote/copilote)");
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
     * Récupère la voiture de l'acteur.
     *
     * @return la voiture de l'acteur.
     */
    public Voiture getVoiture() {
        return voiture;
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
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setNom(String nom) {
        if (nom == null || nom.isEmpty()) {
            logger.warning("Erreur de saisie du nom");
            throw new IllegalArgumentException("Le nom ne peut pas être vide ou null");
        }
        this.nom = nom.substring(0, 1).toUpperCase() + nom.substring(1).toLowerCase();
        return true;
    }

    /**
     * Définit le prénom de l'acteur.
     *
     * @param prenom Le nouveau prénom de l'acteur.
     * @throws IllegalArgumentException Si le prénom est vide ou null.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setPrenom(String prenom) {
        if (prenom == null || prenom.isEmpty()) {
            logger.warning("Erreur de saisie du prenom");
            throw new IllegalArgumentException("Le prénom ne peut pas être vide ou null");
        }
        this.prenom = prenom.substring(0, 1).toUpperCase() + prenom.substring(1).toLowerCase();
        return true;
    }

    /**
     * Définit le numéro de téléphone de l'acteur.
     *
     * @param numTelephone Le nouveau numéro de téléphone de l'acteur.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setNumTelephone(long numTelephone) {
        this.numTelephone = numTelephone;
        return true;
    }

    /**
     * Définit l'adresse mail de l'acteur.
     *
     * @param adresseMail La nouvelle adresse mail de l'acteur.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setAdresseMail(String adresseMail) {
        if (adresseMail == null || !adresseMail.contains("@")) {
            logger.warning("Erreur de saisie du mail");
            throw new IllegalArgumentException("L'adresse mail doit contenir un '@'");
        }
        this.adresseMail = adresseMail;
        return true;
    }

    /**
     * Définit la date de naissance de l'acteur.
     *
     * @param dateNaissance La nouvelle date de naissance de l'acteur.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
        return true;
    }


    /**
     * Définit l'écurie de cet acteur.
     * @param ecurie La nouvelle écurie de cet acteur.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setEcurie(Ecurie ecurie) {
        this.ecurie = ecurie;
        return true;
    }

    /**
     * Définit le poste de l'acteur.
     *
     * @param poste Le nouveau poste de l'acteur.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setPoste(EnumPoste poste) {
        this.poste = poste;
        return true;
    }

    /**
     * Définit le numéro de licence du pilote ou copilote, définit null si se n'est ni un
     * pilote ou un copilote etant donné qu'il n'ont pas de licence
     *
     * @param numLicence
     * @param poste
     * @return true si et seulement si la redéfinition de cet attribut est réussie, false sinon.
     */
    public boolean setNumLicence(EnumPoste poste, Long numLicence) {
        if (poste == EnumPoste.Pilote | poste == EnumPoste.Copilote) {
            this.numLicence = numLicence;
            return true;
        }else {
            this.numLicence = null;
        }
        return false;
    }

    /**
     * Ajoute une spéciale à l'acteur.
     *
     * @param speciale La spéciale à ajouter.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean addSpeciale(Speciale speciale) {
        if (this.ecurie != null) {
            throw new IllegalArgumentException("Un Acteur ne peut pas appartenir à une Ecurie et à des Speciales en même temps.");
        }
        if (!speciales.contains(speciale)) {
            boolean res = speciales.add(speciale);
            if (!speciale.getActeurs().contains(this)) {
                return (speciale.addActeur(this));  // Établir la relation bidirectionnelle
            }
        }
        return false;
    }

    /**
     * Enlève une spéciale de l'acteur.
     *
     * @param speciale La spéciale à enlever.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean enleveSpeciale(Speciale speciale) {
        if (speciales.remove(speciale)) {
            if (speciale.getActeurs().contains(this)) {
                return speciale.enleveActeur(this);  // Rompre la relation bidirectionnelle
            }
        }
        return false;
    }




    public void passerDeEcurieAPlusieursSpeciales(HashSet<Speciale> nouvellesSpeciales) {
        // S'assurer que l'acteur est actuellement dans une écurie
        if (this.ecurie == null) {
            throw new IllegalStateException("L'acteur n'appartient à aucune écurie.");
        }
    }

    /**
     * Redéifinit la voiture liée à cet acteur .
     * @param voiture La voiture à relier.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean setVoiture(Voiture voiture) {
        if ((voiture == null || voiture.getEcurie() != this.ecurie)) {
            return false; // Les objets doivent appartenir à la même écurie
        }
        if ((this.poste != EnumPoste.Pilote) & (this.poste != EnumPoste.Copilote)) {
            throw new IllegalArgumentException("Une voiture ne peut avoir que des pilotes ou copilotes");
        }

        // Supprimer l'acteur de l'écurie
        Ecurie ancienneEcurie = this.ecurie;
        this.ecurie = null;
        ancienneEcurie.enleveActeur(this);

        // Ajouter l'acteur à chacune des nouvelles Speciales
        for (Speciale speciale : speciales) {
            this.addSpeciale(speciale);
        }
        return false;
    }

    public void passerDeSpecialesAEcurie(Ecurie nouvelleEcurie) {
        // S'assurer que l'acteur est actuellement associé à des Speciales
        if (this.speciales.isEmpty()) {
            throw new IllegalStateException("L'acteur n'est associé à aucune Speciale.");
        }

        // Supprimer l'acteur de toutes les Speciales
        HashSet<Speciale> specialesASupprimer = new HashSet<>(this.speciales);
        for (Speciale speciale : specialesASupprimer) {
            this.enleveSpeciale(speciale);
        }

        // Ajouter l'acteur à la nouvelle Ecurie
        this.setEcurie(nouvelleEcurie);
    }


}
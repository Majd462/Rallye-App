package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.AucunActeursDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AucuneVoituresDansEcurie;

import java.util.HashSet;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Classe représentant un écurie.
 */
public class Ecurie {
    private static Logger logger = Logger.getLogger(Ecurie.class.getName());

    private UUID idEcurie;

    private String nom;

    private HashSet<Speciale> speciales = new HashSet<>();

    private HashSet<Acteur> acteurs = new HashSet<>();

    private HashSet<Voiture> voitures = new HashSet<>();

    // Flag pour suivre les mises à jour
    private boolean isUpdating = false;

    /**
     * Constructeur pour la classe Ecurie .
     *
     * @param nom Le nom de l'écurie.
     * @param voitures La collection de voitures de l'écurie.
     * @param acteurs La collection d'acteurs de l'écurie.
     */
    public Ecurie(String nom, HashSet<Voiture> voitures, HashSet<Acteur> acteurs) throws AucuneVoituresDansEcurie, AucunActeursDansEcurie {
        setNom(nom);
        setIdEcurie();

        //Gestion voitures
        if (voitures.isEmpty()) {
            logger.warning("Erreur pas de voiture ajouté");
            throw new AucuneVoituresDansEcurie();
        }
        for (Voiture voiture : voitures) {
            ajoutVoiture(voiture);

        }
        //Gestion acteurs
        if (acteurs.isEmpty()) {
            logger.warning("Erreur pas d'acteur ajouté");
            throw new AucunActeursDansEcurie();
        }

        for (Acteur acteur : acteurs) {
            ajoutActeur(acteur);
        }
        setIdEcurie();
        logger.info("Une écurie a été crée");
    }

    /**
     * Récupère l'identifiant de l'écurie.
     *
     * @return L'identifiant de l'écurie.
     */
    public UUID getIdEcurie() {
        return idEcurie;
    }

    /**
     * Récupère le nom de l'écurie.
     *
     * @return Le nom de l'écurie.
     */
    public String getNom() {
        return nom;
    }



    public void addActeur(Acteur acteur) {
        acteurs.add(acteur);
    }

    public void addVoiture(Voiture voiture) {
        voitures.add(voiture);
    }


    /**
     * Récupère les spéciales de l'écurie.
     *
     * @return Les spéciales de l'écurie.
     */

    public HashSet<Speciale> getSpeciales() {
        return new HashSet<>(speciales);
    }

    /**
     * Récupère les acteurs de l'acteur.
     *
     * @return Les acteurs de l'acteur.
     */
    public HashSet<Acteur> getActeurs() {
        return new HashSet<>(acteurs);
    }

    /**
     * Récupère les voitures de l'acteur.
     *
     * @return Les voitures de l'acteur.
     */
    public HashSet<Voiture> getVoitures() {
        return new HashSet<>(voitures);
    }


    /**
     * Définit l'identifiant de l'écurie.
     */

    void setIdEcurie() {
        this.idEcurie = UUID.randomUUID();
    }

    /**
     * Définit le nom de l'écurie.
     *
     * @param nom Le nouveau nom de l'écurie.
     * @return true si et seulement si la redéfinition de cet attribut est réussie.
     */
    public boolean setNom(String nom) {
        this.nom = nom;
        return getNom().equals(nom);
    }


    /**
     * Ajoute une voiture à l'écurie.
     *
     * @param voiture La voiture à ajouter.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean ajoutVoiture(Voiture voiture)  {
        if (voitures == null || acteurs.contains(voiture)) {
            logger.warning("Erreur, la voiture est null");
            return false;
        }

        // Prevent circular updates
        if (!isUpdating) {
            isUpdating = true;

            // Vérifie si la voiture appartien à une autre écurie.
            if (voiture.getEcurie() != null) {
                voiture.getEcurie().enleveVoiture(voiture);
            }
            voitures.add(voiture);

            voiture.setEcurie(this);

            isUpdating = false;
        }
        return true;
    }

    /**
     * Enlève une voiture de l'écurie.
     *
     * @param voiture La voiture à enlever.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean enleveVoiture(Voiture voiture)  {
        if (voiture == null || !voitures.contains(voiture)) {
            logger.warning("Erreur la voiture est null");
            return false;
        }

        // Prevent circular updates
        if (!isUpdating) {
            if (voitures.size() <= 1) {
                throw new IllegalStateException("Ecurie doit avoir au moins un voiture");
            }

            isUpdating = true;

            voitures.remove(voiture);
            voiture.setEcurie(null);

            isUpdating = false;
        }
        return true;
    }


    /**
     * Ajoute un acteur à l'écurie.
     *
     * @param acteur l'acteur à ajouter.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean ajoutActeur(Acteur acteur) {
        if (!acteurs.contains(acteur)) {
            acteurs.add(acteur);
            return acteur.setEcurie(this);  // Établir la relation bidirectionnelle
        }
        return false;
    }

    /**
     * Enlève un acteur de l'écurie.
     *
     * @param acteur l'acteur à enlever.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean enleveActeur(Acteur acteur) {
        if (acteurs.remove(acteur)) {
            return acteur.setEcurie(null);  // Rompre la relation bidirectionnelle
        }
        return false;
    }

    /**
     * Ajoute une spéciale à l'écurie.
     *
     * @param speciale la spéciale à ajouter.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean ajoutSpeciale(Speciale speciale) {
        if (speciale == null || speciales.contains(speciale)) {
            return false;
        }

        if (!isUpdating) {
            isUpdating = true;

            // Ajout réciproque
            speciales.add(speciale);
            if (!speciale.getEcuries().contains(this)) {
                speciale.addEcurie(this); // Mise à jour réciproque
            }

            isUpdating = false;
        }
        return true;
    }

    /**
     * Enlève une spéciale de l'écurie.
     *
     * @param speciale la spéciale à enlever.
     * @return true si et seulement si la redéfinition de cet attribut est réussie
     * ainsi que celle de l'attribut correspondant est réussie,  false sinon.
     */
    public boolean enleveSpeciale(Speciale speciale) {
        if (speciale == null || !speciales.contains(speciale)) {
            return false;
        }

        if (!isUpdating) {
            if (speciales.size() <= 1) {
                throw new IllegalStateException("Ecurie doit avoir au moins une Speciale");
            }

            isUpdating = true;

            speciales.remove(speciale);
            if (speciale.getEcuries().contains(this)) {
                speciale.enleveEcurie(this); // Mise à jour réciproque
            }

            isUpdating = false;
        }
        return true;
    }




}

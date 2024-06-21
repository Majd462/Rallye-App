package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.AucunActeursDansEcurie;
import fr.uga.iut2.genevent.modele.Exception.AucuneVoituresDansEcurie;

import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;
import java.util.logging.Logger;

public class Ecurie {
    private static Logger logger = Logger.getLogger(Ecurie.class.getName());
    private UUID idEcurie;

    private String nom;

    private HashSet<Speciale> speciales = new HashSet<>();

    private HashSet<Acteur> acteurs = new HashSet<>();

    private HashSet<Voiture> voitures = new HashSet<>();

    // Flag pour suivre les mises à jour
    private boolean isUpdating = false;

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

    public UUID getIdEcurie() {
        return idEcurie;
    }

    public String getNom() {
        return nom;
    }


    public void addActeur(Acteur acteur) {
        acteurs.add(acteur);
    }

    public void addVoiture(Voiture voiture) {
        voitures.add(voiture);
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


    void setIdEcurie() {
        this.idEcurie = UUID.randomUUID();
    }

    public boolean setNom(String nom) {
        this.nom = nom;
        return Objects.equals(getNom(), nom);
    }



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


    public boolean ajoutActeur(Acteur acteur) {
        if (!acteurs.contains(acteur)) {
            acteurs.add(acteur);
            return acteur.setEcurie(this);  // Établir la relation bidirectionnelle
        }
        return false;
    }

    public boolean enleveActeur(Acteur acteur) {
        if (acteurs.remove(acteur)) {
            return acteur.setEcurie(null);  // Rompre la relation bidirectionnelle
        }
        return false;
    }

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

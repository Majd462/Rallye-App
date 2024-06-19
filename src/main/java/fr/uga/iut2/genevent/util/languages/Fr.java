package fr.uga.iut2.genevent.util.languages;

/**
 * Enumération permettant de réunir tout les textes de l'application en français
 */
public enum Fr {
    NOM_APPLI("MyRally"),

    MESSAGE_ERREUR("Une erreur est survenue"),
    MESSAGE_REUSSITE("Opération réussie"),

    CHOIX_ACTEUR("Choix d'un Acteur"),
    CHOIX_SPECIALE("Choix d'une spéciale"),


    // TEXTE POUR LES DIFFERENTS TYPE DE SURFACE
    ASPHALTE("Asphalte"),
    TERRE("Terre"),
    SABLE("Sable"),
    NEIGE("Neige"),
    GLACE("Glace"),
    GRAVIER("Gravier"),

    // TEXTE POUR LES DIFFERENTS POSTE DES ACTEURS
    PILOTE("Pilote"),
    COPILOTE("Copilote"),
    MECANICIEN("Mécanicien"),
    COMMISSAIRE_DE_COURSE("Commissaire de Course"),
    SECURITE("Sécurité"),
    PERSONNEL_SOIGNANT("Personnel Soignant"),

    // TEXTE POUR LES MOTRICITE
    AWD("AWD"),
    RWD("RWD"),
    FWD("FWD"),

    // TEXTE POUR LES REFROIDISSEMENT
    AIR("Air"),
    LIQUIDE("Liquide");

    private final String text;

    Fr(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }
}
package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Exception.*;

import java.util.UUID;

/**
 * Classe représentant une fiche technique de voiture.
 */
public class FicheTechnique {
    private EnumMotricite motricite;
    private int poidsVide;
    private int tailleReservoire;
    private float cylindree;
    private int nbChevaux;
    private int nbCylindre;
    private boolean turbo;
    private int couple;
    private Voiture voiture;

    private UUID idFicheTechnique;

    /**
     * Constructeur de la classe FicheTechnique.
     *
     * @param motricite Le type de motricité de la voiture.
     * @param poidsVide Le poids à vide de la voiture.
     * @param tailleReservoire La taille du réservoir de la voiture.
     * @param cylindree La cylindrée de la voiture.
     * @param nbChevaux Le nombre de chevaux de la voiture.
     * @param nbCylindre Le nombre de cylindres de la voiture.
     * @param turbo Si la voiture a un turbo ou non.
     * @param couple Le couple de la voiture.
     * @param voiture La voiture associée à cette fiche technique.
     *
     * @throws CoupleErreurException Si le couple est invalide.
     * @throws CylindreeErreurException Si la cylindrée est invalide.
     * @throws NbChevauxErreurException Si le nombre de chevaux est invalide.
     * @throws NbCylindreException Si le nombre de cylindres est invalide.
     */
    public FicheTechnique(EnumMotricite motricite, int poidsVide, int tailleReservoire,
                          float cylindree, int nbChevaux, int nbCylindre, boolean turbo, int couple, Voiture voiture)
            throws CoupleErreurException, CylindreeErreurException, NbChevauxErreurException, NbCylindreException, AutreElementRelationPresentException {

        setIdFicheTechnique();
        setMotricite(motricite);
        setPoidsVide(poidsVide);
        setTailleReservoire(tailleReservoire);
        setCylindree(cylindree);
        setNbChevaux(nbChevaux);
        setNbCylindre(nbCylindre);
        setTurbo(turbo);
        setCouple(couple);
        setVoiture(voiture);
    }

    /**
     * Getter pour l'identifiant de la fiche technique.
     *
     * @return L'identifiant de la fiche technique.
     */
    public UUID getIdFicheTechnique() {
        return idFicheTechnique;
    }

    /**
     * Getter pour le type de motricité de la voiture.
     *
     * @return Le type de motricité de la voiture.
     */
    public EnumMotricite getMotricite() {
        return motricite;
    }

    /**
     * Getter pour le poids à vide de la voiture.
     *
     * @return Le poids à vide de la voiture.
     */
    public int getPoidsVide() {
        return poidsVide;
    }

    /**
     * Getter pour la taille du réservoir de la voiture.
     *
     * @return La taille du réservoir de la voiture.
     */
    public int getTailleReservoire() {
        return tailleReservoire;
    }

    /**
     * Getter pour la cylindrée de la voiture.
     *
     * @return La cylindrée de la voiture.
     */
    public float getCylindree() {
        return cylindree;
    }

    /**
     * Getter pour le nombre de chevaux de la voiture.
     *
     * @return Le nombre de chevaux de la voiture.
     */
    public int getNbChevaux() {
        return nbChevaux;
    }

    /**
     * Getter pour le nombre de cylindres de la voiture.
     *
     * @return Le nombre de cylindres de la voiture.
     */
    public int getNbCylindre() {
        return nbCylindre;
    }

    /**
     * Getter pour le couple de la voiture.
     *
     * @return Le couple de la voiture.
     */
    public int getCouple() {
        return couple;
    }

    /**
     * Getter pour le turbo de la voiture.
     *
     * @return Le turbo de la voiture.
     */
    public boolean isTurbo() {
        return turbo;
    }

    /**
     * Getter pour la voiture associée à cette fiche technique.
     *
     * @return La voiture associée à cette fiche technique.
     */
    public Voiture getVoiture() {
        return voiture;
    }

    /**
     * Setter pour l'identifiant de la fiche technique. Cela génère un nombre aléatoire et unique à la fiche technique
     */
    private void setIdFicheTechnique() {
        this.idFicheTechnique = UUID.randomUUID();
    }

    /**
     * Setter pour le type de motricité de la voiture.
     *
     * @param motricite Le type de motricité de la voiture.
     */
    public void setMotricite(EnumMotricite motricite) {
        this.motricite = motricite;
    }

    /**
     * Setter pour le poids à vide de la voiture.
     *
     * @param poidsVide Le poids à vide de la voiture.
     */
    public void setPoidsVide(int poidsVide) {
        if(poidsVide < 0) {
            this.poidsVide = 0;
        }
        else {
            this.poidsVide = poidsVide;
        }
    }

    /**
     * Setter pour la taille du réservoir de la voiture.
     *
     * @param tailleReservoire La taille du réservoir de la voiture.
     * @throws IllegalArgumentException Si la taille du réservoir est invalide.
     */
    public void setTailleReservoire(int tailleReservoire) {
        if (tailleReservoire < 30 || tailleReservoire > 100) {
            throw new IllegalArgumentException("Taille du réservoir doit être entre 30 et 100 litres");
        }
        this.tailleReservoire = tailleReservoire;
    }

    /**
     * Setter pour la cylindrée de la voiture.
     *
     * @param cylindree La cylindrée de la voiture.
     * @throws CylindreeErreurException Si la cylindrée est invalide.
     */
    public void setCylindree(float cylindree) throws CylindreeErreurException {
        if (cylindree < 1.0 || cylindree > 8) {
            throw new CylindreeErreurException();
        }
        this.cylindree = cylindree;
    }

    /**
     * Setter pour le nombre de chevaux de la voiture.
     *
     * @param nbChevaux Le nombre de chevaux de la voiture.
     * @throws NbChevauxErreurException Si le nombre de chevaux est invalide.
     */
    public void setNbChevaux(int nbChevaux) throws NbChevauxErreurException {
        if (nbChevaux < 50 || nbChevaux > 1999) {
            throw new NbChevauxErreurException();
        }
        this.nbChevaux = nbChevaux;
    }

    /**
     * Setter pour le nombre de cylindres de la voiture.
     *
     * @param nbCylindre Le nombre de cylindres de la voiture.
     * @throws NbCylindreException Si le nombre de cylindres est invalide.
     */
    public void setNbCylindre(int nbCylindre) throws NbCylindreException {
        if (nbCylindre < 3 || nbCylindre > 12) {
            throw new NbCylindreException(nbCylindre);
        }
        this.nbCylindre = nbCylindre;
    }

    /**
     * Setter pour le turbo de la voiture.
     *
     * @param turbo Le turbo de la voiture.
     */
    public void setTurbo(boolean turbo) {
        this.turbo = turbo;
    }

    /**
     * Setter pour le couple de la voiture.
     *
     * @param couple Le couple de la voiture.
     * @throws CoupleErreurException Si le couple est invalide.
     */
    public void setCouple(int couple) throws CoupleErreurException {
        if (couple < 200 || couple > 1000) {
            throw new CoupleErreurException();
        }
        this.couple = couple;
    }

    /**
     * setter de voiture.
     *
     * @param voiture l'objet Voiture à définir.
     */
    public boolean setVoiture(Voiture voiture) throws AutreElementRelationPresentException {
        if (voiture == null) {
            this.voiture = voiture;
            return getVoiture() == voiture;
        }

        //Si voiture à redéfinir est déja défini, alors lancer exception AutreElementRelationPresentException (Deja present)
        if (this.voiture ==voiture) {
            throw new AutreElementRelationPresentException(this.getClass(),"voiture", "ficheTechnique");
        } else {
            //Sinon, redéfinion attribut voiture
            if (this.voiture != null) {
                this.voiture.setFicheTechnique(null);
            }
            this.voiture = voiture;
        }

        //Redéfinition attribut de l'objet correspondant.
        boolean resAjout = false;
        try {
            resAjout = voiture.setFicheTechnique(this);
        } catch (AutreElementRelationPresentException e) {
            //Si cet objet deja present dans l'autre objet
            if (e.getObjetPresent().equals(Voiture.class) & e.getRolesCorrespondantPresent().equals("voiture") & e.getRolesActuelsPresent().equals("ficheTechnique")) {
                System.out.println("Message");
                //Interruption
                return false;
            }
        }

        return (getVoiture() == voiture)  & resAjout;
    }
}
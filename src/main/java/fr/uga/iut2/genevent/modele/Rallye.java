package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.ChronoErrorRallye;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;

public class Rallye implements Serializable {

    private int idRallye;

    private String nom;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private HashSet<Speciale> speciales = new HashSet<>();

    public Rallye(int idRallye, String nom, LocalDate dateDebut, LocalDate dateFin, Collection<Speciale> speciales) throws ChronoErrorRallye {
        if (dateFin.isBefore(dateDebut)) {
            throw new ChronoErrorRallye();
        }
        setIdRallye(idRallye);
        setNom(nom);
        setDateDebut(dateDebut);
        setDateFin(dateFin);
        this.speciales.addAll(speciales);
    }

    public int getIdRallye() {
        return idRallye;
    }

    private boolean setIdRallye(int idRallye) {
        this.idRallye = idRallye;
        /*Code a completer*/
        return true;
    }

    public String getNom() {
        return nom;
    }

    public boolean setNom(String nom) {
        if (nom !=null && !nom.isEmpty()) {
            this.nom = nom;
            return true;
        } else {
            return false;
        }

    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public boolean setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
        return true;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public int getDuree() {
        return ((int) ChronoUnit.DAYS.between(dateDebut, dateFin));
    }

    public boolean setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;

        if (this.dateFin !=dateFin) {
            return false;
        } else {
            return true;
        }
    }

    public boolean ajouteSpeciale(Speciale speciale) {
        return speciales.add(speciale);
    }

    public boolean enleveSpeciale(Speciale speciale) {
        return speciales.remove(speciale);
    }


}

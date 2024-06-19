package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;
import fr.uga.iut2.genevent.modele.Exception.*;

import java.sql.Time;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class EcurieTest {


    @org.junit.jupiter.api.Test
    void getIdEcurie() {
    }


    @org.junit.jupiter.api.Test
    void getNom() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        FicheTechnique f1 = null;
        try {
            f1 = new FicheTechnique(EnumMotricite.AWD,1200,
                    5.5f, 120, 4, true, 500);
        } catch (NbChevauxErreurException | NbCylindreException | CylindreeErreurException |
                 PoidsVideException| CoupleErreurException ignored) {}

        assert f1 != null;


        Voiture v1 = new Voiture("Citron",EnumMotricite.AWD,1200,
                5.5f, 120, 4, true, 500);

        Voiture v2 = new Voiture("Mercedes",EnumMotricite.AWD,1200,
                5.5f, 120, 4, true, 500);

        HashSet<Speciale> speciales = new HashSet<>();
        speciales.add(new Speciale(1,"sp1", new Time(10, 10, 8),
                2,2,"depart", "arrive", EnumTypeSurface.Gravier,
                new HashSet<>(), new HashSet<>()));

        HashSet<Voiture> voitures = new HashSet<>();
        voitures.add(v1);

        HashSet<Acteur> acteurs = new HashSet<>();
        acteurs.add(new Acteur());

        Ecurie a = null;
        try {
            a = new Ecurie(1,"Ecurie de la Plaine", speciales, voitures, acteurs);
        } catch (AucunActeursDansEcurie | AucuneSpecialesDansEcurie | AucuneVoituresDansEcurie ignored){}


        assert a != null;
        assertEquals(a.getNom(), "Ecurie de la Plaine");
    }

    @org.junit.jupiter.api.Test
    void getSpeciales() {
    }

    @org.junit.jupiter.api.Test
    void getActeurs() {
    }

    @org.junit.jupiter.api.Test
    void getVoitures() {
    }

    @org.junit.jupiter.api.Test
    void setNom() {
    }

    @org.junit.jupiter.api.Test
    void ajoutVoiture() {
    }

    @org.junit.jupiter.api.Test
    void enleveVoiture() {
    }

    @org.junit.jupiter.api.Test
    void ajoutActeur() {
    }

    @org.junit.jupiter.api.Test
    void enleveActeur() {
    }
}
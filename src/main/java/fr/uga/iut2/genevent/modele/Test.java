package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;
import fr.uga.iut2.genevent.modele.Exception.*;

import java.sql.Time;
import java.util.HashSet;


public class Test {

    public static void main(String[] args) throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AucunActeursDansEcurie, AucuneSpecialesDansEcurie, AucuneVoituresDansEcurie, AutreElementRelationPresentException, PoidsVideException {

        System.out.println();


        FicheTechnique f1 = new FicheTechnique(EnumMotricite.AWD,1200,
                5.5f, 120, 4, true, 500);

        FicheTechnique f2 = new FicheTechnique(EnumMotricite.RWD,1500,
                8, 120, 4, true, 500);


        Voiture v1 = new Voiture("Citron",EnumMotricite.AWD,1200,
                5.5f, 120, 4, true, 500);
        Voiture v2 = new Voiture("Citron",EnumMotricite.AWD,1200,
                5.5f, 120, 4, true, 500);
        Voiture v3 = new Voiture("Citron",EnumMotricite.AWD,1200,
                5.5f, 120, 4, true, 500);


        HashSet<Speciale> speciales = new HashSet<>();
        speciales.add(new Speciale(1,"sp1", new Time(10, 10, 8),
                2,2,"depart", "arrive", EnumTypeSurface.Gravier,
                new HashSet<>(), new HashSet<>()));

        HashSet<Voiture> voitures = new HashSet<>();
        voitures.add(v1);

        HashSet<Acteur> acteurs = new HashSet<>();
        acteurs.add(new Acteur());
        acteurs.add(new Acteur());

        Ecurie e1 = new Ecurie(1,"POMME", speciales, voitures, acteurs);
        e1.ajoutVoiture(v1);
        v2.setEcurie(e1);
        v3.setEcurie(e1);
        Ecurie e2 = new Ecurie(2,"ANANAS", speciales, voitures, acteurs);
        e2.ajoutVoiture(v1);

        //e1.ajoutVoiture(v1);
        v2.setEcurie(e1);
        e1.enleveVoiture(v2);
        e1.enleveVoiture(v1);



        System.out.println("test");




    }
}

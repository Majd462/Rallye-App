package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.*;
import fr.uga.iut2.genevent.modele.Exception.*;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.Assert.*;

public class EcurieTest {
    @Test
    public void testUUIDUniqueness() throws AucunActeursDansEcurie, AucuneVoituresDansEcurie, NbChevauxErreurException,
            NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException, AucuneSpecialesDansEcurie {
        // On crée une liste de uuids d'ecuries
        Set<UUID> uuids = new HashSet<>();
        HashSet<Voiture> voitures = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();
        String nom = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(10,12,50);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Speciale> speciales = new HashSet<>();




        acteurs.add(new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Pilote,
                LocalDate.of(1974, 2, 26)
        ));

        speciales.add(new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs));


        for (int i = 0; i < 10000; i++) {
            // On crée une boucle de 10 millions d'itérations qui crée un nouvel objet Ecurie et s'assure que l'uid de l'ecurie n'existe pas

            Ecurie ecurie = new Ecurie(
                    "test",
                    new HashSet<>(Arrays.asList(new Voiture("test",
                            1,
                            EnumMotricite.AWD,
                            1500,
                            EnumRefroidissement.Air,
                            2.0f,
                            150,
                            4,
                            true,
                            300
                    ))),
                    acteurs
                    );
            ecurie.setIdEcurie();

            // Si deux uuid d'ecuries sont identiques alors on renvois une erreur à notre test
            assertFalse("UUID non unique", uuids.contains(ecurie.getIdEcurie()));
            uuids.add(ecurie.getIdEcurie());
        }
    }

    @Test
    public void testVoitureMethods() throws AucunActeursDansEcurie, AucuneVoituresDansEcurie, NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException, AucuneSpecialesDansEcurie {
        HashSet<Voiture> voitures = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();
        String nom = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(10,12,50);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Speciale> speciales = new HashSet<>();


        voitures.add(new Voiture("test",
                1,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300
        ));

        acteurs.add(new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Pilote,
                LocalDate.of(1974, 2, 26)
        ));

        speciales.add(new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs));


        Ecurie ecurie = new Ecurie(
                "test",
                voitures,
                acteurs
        );


        Voiture voiture = new Voiture("test",
                1,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300
        );

        // Test ajoutVoiture
        assertTrue(ecurie.ajoutVoiture(voiture));
        assertTrue(ecurie.getVoitures().contains(voiture));

        // Test enleveVoiture
        // Test avec une valeur inférieure à la limite
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            ecurie.enleveVoiture(voiture);
        });

        ecurie.ajoutVoiture(new Voiture("test",
                1,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300)
        );


        assertTrue(ecurie.enleveVoiture(voiture));
        assertFalse(ecurie.getVoitures().contains(voiture));

        // Test en essayant enlever voiture non présente dans écurie
        assertFalse(ecurie.enleveVoiture(voiture));


        ecurie.ajoutVoiture(new Voiture("test",
                1,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300)
        );





    }

    @Test
    public void testActeurMethods() throws AucunActeursDansEcurie, AucuneVoituresDansEcurie, NbChevauxErreurException,
            NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException, AucuneSpecialesDansEcurie {
        HashSet<Voiture> voitures = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();
        String nom = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(10,12,50);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Speciale> speciales = new HashSet<>();


        voitures.add(new Voiture("test",
                1,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300
        ));

        acteurs.add(new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Pilote,
                LocalDate.of(1974, 2, 26)
        ));

        speciales.add(new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs));


        Ecurie ecurie = new Ecurie(
                "test",
                voitures,
                acteurs
        );

        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Pilote,
                LocalDate.of(1974, 2, 26)
        );

        // Test ajoutActeur
        assertTrue(ecurie.ajoutActeur(acteur));
        assertTrue(ecurie.getActeurs().contains(acteur));

        // Test enleveActeur
        assertTrue(ecurie.enleveActeur(acteur));
        assertFalse(ecurie.getActeurs().contains(acteur));
    }

    @Test
    public void ajoutVoiture() throws NbChevauxErreurException, NbCylindreException, PoidsVideException, CylindreeErreurException, CoupleErreurException, AucunActeursDansEcurie, AucuneVoituresDansEcurie {
        //Initialisation des objets et des dépendences
        HashSet<Voiture> voitures = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();


        Voiture voiture1 = new Voiture("test",
                1,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300
        );

        Voiture voiture2 = new Voiture("test",
                2,
                EnumMotricite.AWD,
                1500,
                EnumRefroidissement.Air,
                2.0f,
                150,
                4,
                true,
                300
        );


        voitures.add(voiture1);

        acteurs.add(new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        ));


        Ecurie ecurie1 = new Ecurie(
                "test1",
                voitures,
                acteurs
        );

        //Test si voiture1 est contenu dans ecurie2
        assertTrue(ecurie1.getVoitures().contains(voiture1));
        assertEquals(ecurie1, voiture1.getEcurie());

        ecurie1.ajoutVoiture(voiture2);

        //Test quand passage à une autre écurié.
        Ecurie ecurie2 = new Ecurie("test2", voitures, acteurs);

        assertTrue(ecurie2.getVoitures().contains(voiture1));

        assertFalse(ecurie2.getVoitures().contains(voiture2));

        assertFalse(ecurie1.getVoitures().contains(voiture1));


        Exception exception = assertThrows(IllegalStateException.class, () -> {
            new Ecurie(
                    "test2",
                    voitures,
                    acteurs
            );
        });










    }
}


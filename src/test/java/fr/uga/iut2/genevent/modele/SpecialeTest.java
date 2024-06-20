package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Exception.*;
import fr.uga.iut2.genevent.modele.Enum.*;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.Assert.*;

public class SpecialeTest {
    @Test
    public void testUUIDUniqueness() {
        // On crée une liste de uuids de speciales
        Set<UUID> uuids = new HashSet<>();

            String nom = "Speciale 1";
            LocalTime heureDebut = LocalTime.of(5,10,12);
            int distance = 500;
            int denivele = 2000;
            String lieuDepart = "Paris";
            String lieuArrive = "Lyon";
            EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
            HashSet<Ecurie> ecuries = new HashSet<>();
            HashSet<Acteur> acteurs = new HashSet<>();

        for (int i = 0; i < 10000; i++) {
            // On crée une boucle de 10 millions d'itérations qui crée un nouvel objet Speciale et s'assure que l'uid de la speciale n'existe pas
            Speciale speciale = new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);

            speciale.setIdSpeciale();

            // Si deux uuid de speciales sont identiques alors on renvois une erreur à notre test
            assertFalse("UUID non unique", uuids.contains(speciale.getIdSpeciale()));
            uuids.add(speciale.getIdSpeciale());
        }
    }

    @Test
    public void testActeurMethods() {
        String nom = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(5,10,12);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();

        Speciale speciale = new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        // Test addActeur
        assertTrue(speciale.addActeur(acteur));
        assertTrue(speciale.getActeurs().contains(acteur));

        // Test enleveActeur
        assertTrue(speciale.enleveActeur(acteur));
        assertFalse(speciale.getActeurs().contains(acteur));
    }

    @Test
    public void testEcurieMethods() throws AucunActeursDansEcurie, AucuneVoituresDansEcurie, NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException, AucuneSpecialesDansEcurie {
        String nom = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(10,12,50);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Speciale> speciales = new HashSet<>();
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();

        Speciale speciale = new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);

        HashSet<Voiture> voitures = new HashSet<>();
        HashSet<Voiture> voitures2 = new HashSet<>();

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

        voitures2.add(new Voiture("test2",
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
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        ));


        speciales.add(new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs));

        Speciale speciale2 = new Speciale("TestSpeciale2", heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);



        Ecurie ecurie = new Ecurie(
                "test",
                voitures,
                acteurs
        );

        // Test addEcurie
        assertTrue(speciale.addEcurie(ecurie));
        assertTrue(speciale.getEcuries().contains(ecurie));

        // Test enleveEcurie

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            assertTrue(speciale.enleveEcurie(ecurie));
        });

        assertTrue(speciale.getEcuries().contains(ecurie));

        Ecurie ecurie1 = new Ecurie("Ecurie2", voitures2, acteurs);
        System.out.println(ecurie1);
        speciale.addEcurie(ecurie1);

        //Ajout d'une speciale à Ecurie pour maintenir la conforminté de la cardinalité
        speciale2.addEcurie(ecurie);

        assertTrue(speciale.enleveEcurie(ecurie));
        assertFalse(speciale.getEcuries().contains(ecurie));


    }


}

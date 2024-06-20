package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.*;
import fr.uga.iut2.genevent.modele.Exception.ChronoErrorRallye;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

import static org.junit.Assert.*;

public class RallyeTest {
    @Test
    public void testUUIDUniqueness() throws ChronoErrorRallye {
        String nom = "Test Rallye";
        LocalDate dateDebut = LocalDate.now();
        LocalDate dateFin = LocalDate.now().plusDays(1);
        Collection<Speciale> speciales = new ArrayList<>();

        Set<UUID> uuids = new HashSet<>();

        for (int i = 0; i < 10000; i++) {
            Rallye rallye = new Rallye(nom, dateDebut, dateFin, speciales);

            assertFalse("UUID n'est pas unique", uuids.contains(rallye.getIdRallye()));
            uuids.add(rallye.getIdRallye());
        }
    }

    @Test
    public void testSetNom() throws ChronoErrorRallye {
        String nom = "Test Rallye";
        LocalDate dateDebut = LocalDate.now();
        LocalDate dateFin = LocalDate.now().plusDays(1);
        Collection<Speciale> speciales = new ArrayList<>();

        // Initialisation
        Rallye rallye = new Rallye(nom, dateDebut, dateFin, speciales);

        // Action & Vérification
        assertTrue("La méthode doit renvoyer true lorsqu'un nom valide est fourni", rallye.setNom("Test Rallye"));
        assertEquals("Le nom doit être correctement défini", "Test Rallye", rallye.getNom());

        assertFalse("La méthode doit renvoyer false lorsqu'une chaîne vide est fournie", rallye.setNom(""));
        assertFalse("La méthode doit renvoyer false lorsqu'un null est fourni", rallye.setNom(null));
    }

    @Test
    public void testSetDateFin() throws ChronoErrorRallye {
        String nom = "Test Rallye";
        LocalDate dateDebut = LocalDate.now();
        LocalDate dateFin = LocalDate.now().plusDays(1);
        Collection<Speciale> speciales = new ArrayList<>();

        // Initialisation
        Rallye rallye = new Rallye(nom, dateDebut, dateFin, speciales);

        // Action
        boolean result = rallye.setDateFin(dateFin);

        // Vérification
        assertTrue("La méthode doit renvoyer true lorsqu'une date valide est fournie", result);
        assertEquals("La date doit être correctement définie", dateFin, rallye.getDateFin());

        // Test avec une date différente
        LocalDate differentDate = LocalDate.now().plusDays(2);
        result = rallye.setDateFin(differentDate);
        assertTrue("La méthode doit renvoyer true lorsqu'une date différente est fournie", result);
        assertEquals("La date doit être correctement définie", differentDate, rallye.getDateFin());
    }


    @Test
    public void testAjouteSpeciale() throws ChronoErrorRallye {
        String nomRallye = "Test Rallye";
        LocalDate dateDebut = LocalDate.now();
        LocalDate dateFin = LocalDate.now().plusDays(1);
        Collection<Speciale> speciales = new ArrayList<>();

        // Initialisation
        Rallye rallye = new Rallye(nomRallye, dateDebut, dateFin, speciales);

        String nomSpeciale = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(5,10,0);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();

        Speciale speciale = new Speciale(nomSpeciale, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);

        // Action
        boolean result = rallye.ajouteSpeciale(speciale);

        // Vérification
        assertTrue("La méthode doit renvoyer true lorsqu'une speciale valide est fournie", result);
        assertTrue("La speciale doit être correctement ajoutée", rallye.getSpeciales().contains(speciale));
    }

    @Test
    public void testEnleveSpeciale() throws ChronoErrorRallye {
        String nomRallye = "Test Rallye";
        LocalDate dateDebut = LocalDate.now();
        LocalDate dateFin = LocalDate.now().plusDays(1);
        Collection<Speciale> speciales = new ArrayList<>();

        // Initialisation
        Rallye rallye = new Rallye(nomRallye, dateDebut, dateFin, speciales);


        String nomSpeciale = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(5,10,0);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();

        Speciale speciale = new Speciale(nomSpeciale, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);
        Speciale speciale1 = new Speciale(nomSpeciale+"1", heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs);


        rallye.ajouteSpeciale(speciale);
        rallye.ajouteSpeciale(speciale1);

        // Action
        boolean result = rallye.enleveSpeciale(speciale);

        // Vérification
        assertTrue("La méthode doit renvoyer true lorsqu'une speciale valide est fournie", result);
        assertFalse("La speciale doit être correctement supprimée", rallye.getSpeciales().contains(speciale));

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            rallye.enleveSpeciale(speciale1);
        });

    }
}

package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumPoste;
import fr.uga.iut2.genevent.modele.Enum.EnumRefroidissement;
import fr.uga.iut2.genevent.modele.Enum.EnumTypeSurface;
import fr.uga.iut2.genevent.modele.Exception.*;
import org.apache.commons.beanutils.LazyDynaClass;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.Assert.*;

public class ActeurTest {

    @Test
    public void testGetNom() {
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        assertEquals("Loeb", acteur.getNom());

        acteur.setNom("loeb");
        assertEquals("Loeb", acteur.getNom());

    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetNomEmpty() {
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        acteur.setNom("");
    }

    @Test
    public void testGetPrenom() {
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        acteur.setPrenom("Sebastien");
        assertEquals("Sebastien", acteur.getPrenom());

        acteur.setPrenom("sebastien");
        assertEquals("Sebastien", acteur.getPrenom());

    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetPrenomEmpty() {
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        acteur.setPrenom("");
    }

    @Test
    public void testSetNumTelephone() {
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        // Test avec un numéro de téléphone valide
        long numTelephone = 1234567890L;
        acteur.setNumTelephone(numTelephone);
        assertEquals(numTelephone, acteur.getNumTelephone());

        // Test avec un autre numéro de téléphone valide
        long numTelephone2 = 9876543210L;
        acteur.setNumTelephone(numTelephone2);
        assertEquals(numTelephone2, acteur.getNumTelephone());
    }

    @Test
    public void testUUIDUniqueness() {
        // On crée une liste de uuids d'acteurs
        Set<UUID> uuids = new HashSet<>();
        for (int i = 0; i < 10000; i++) {
            // On crée une boucle de 10 millions d'itérations qui crée un nouvel objet Acteur et s'assure que l'uid de l'acteur n'existe pas
            Acteur acteur = new Acteur(
                    "Loeb",
                    "Sebastien",
                    799999999,
                    "seb.loeb@gmail.com",
                    EnumPoste.Copilote,
                    LocalDate.of(1974, 2, 26)
            );
            acteur.setIdActeur();

            // Si deux uuid d'acteurs sont identiques alors on renvois une erreur à notre test
            assertFalse("UUID non unique", uuids.contains(acteur.getIdActeur()));
            uuids.add(acteur.getIdActeur());
        }
    }

    @Test
    public void testSetAdresseMail() {
        Acteur acteur = new Acteur(
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        // Test avec une adresse mail valide
        String adresseMail = "test@example.com";
        acteur.setAdresseMail(adresseMail);
        assertEquals(adresseMail, acteur.getAdresseMail());

        // Test avec une autre adresse mail valide
        String adresseMail2 = "example@test.com";
        acteur.setAdresseMail(adresseMail2);
        assertEquals(adresseMail2, acteur.getAdresseMail());

        // Test avec une adresse mail null (doit lever une exception)
        try {
            acteur.setAdresseMail(null);
            fail("Une exception IllegalArgumentException aurait dû être levée");
        } catch (IllegalArgumentException e) {

        }

        // Test avec une adresse mail sans '@' (doit lever une exception)
        try {
            acteur.setAdresseMail("test.com");
            fail("Une exception IllegalArgumentException aurait dû être levée");
        } catch (IllegalArgumentException e) {

        }
    }

    @Test
    public void testSetDateNaissance() {
        Acteur utilisateur = new Acteur(
                "Loeb",
                "Sebastien",
                123456789,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        // Test avec une date de naissance valide
        LocalDate dateNaissance = LocalDate.of(1990, 1, 1);
        utilisateur.setDateNaissance(dateNaissance);
        assertEquals(dateNaissance, utilisateur.getDateNaissance());

        // Test avec une autre date de naissance valide
        LocalDate dateNaissance2 = LocalDate.of(2000, 12, 31);
        utilisateur.setDateNaissance(dateNaissance2);
        assertEquals(dateNaissance2, utilisateur.getDateNaissance());

        // Test avec une date de naissance null
        utilisateur.setDateNaissance(null);
        assertNull(utilisateur.getDateNaissance());
    }

    @Test
    public void testEcurieSpeciale() throws NbChevauxErreurException, NbCylindreException, PoidsVideException, CylindreeErreurException, CoupleErreurException, AucunActeursDansEcurie, AucuneVoituresDansEcurie {
        HashSet<Speciale> speciales = new HashSet<>();
        String nom = "Speciale 1";
        LocalTime heureDebut = LocalTime.of(8, 30);
        int distance = 500;
        int denivele = 2000;
        String lieuDepart = "Paris";
        String lieuArrive = "Lyon";
        HashSet<Ecurie> ecuries = new HashSet<>();
        HashSet<Voiture> voitures = new HashSet<>();
        HashSet<Acteur> acteurs = new HashSet<>();
        EnumTypeSurface typeSurface = EnumTypeSurface.Asphalte;



        Acteur utilisateur = new Acteur(
                "Loeb",
                "Sebastien",
                123456789,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        Acteur utilisateur1 = new Acteur(
                "Loeb",
                "Paul",
                123456789,
                "seb.loeb@gmail.com",
                EnumPoste.Copilote,
                LocalDate.of(1974, 2, 26)
        );

        acteurs.add(utilisateur);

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

        Ecurie ecurie = new Ecurie(
                "test",
                voitures,
                acteurs
        );


        speciales.add(new Speciale(nom, heureDebut, distance, denivele, lieuDepart, lieuArrive, typeSurface, ecuries, acteurs));


    }
}

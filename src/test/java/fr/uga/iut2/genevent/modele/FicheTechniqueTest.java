package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Exception.*;
import fr.uga.iut2.genevent.modele.FicheTechnique;
import org.junit.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.Assert.*;

public class FicheTechniqueTest {

    @Test
    public void testUUIDUniqueness() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        // On crée une liste de uuids de ficheTechnique
        Set<UUID> uuids = new HashSet<>();
        for (int i = 0; i < 10000; i++) {
            // On crée une boucle de 10 millions d'itérations qui crée un nouvel objet ficheTechnique et s'assure que l'uid de la nouvelle fiche n'existe pas
            FicheTechnique fiche = new FicheTechnique(
                    EnumMotricite.AWD,
                    1500,
                    50,
                    2.0f,
                    150,
                    4,
                    true,
                    300,
                    null
            );
            // Si deux uuid de ficheTechnique sont identiques alors on renvois une erreur à notre test
            assertFalse("UUID non unique", uuids.contains(fiche.getIdFicheTechnique()));
            uuids.add(fiche.getIdFicheTechnique());
        }
    }


    @Test
    public void testSetMotricite() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );
        fiche.setMotricite(EnumMotricite.AWD);
        assertEquals(EnumMotricite.AWD, fiche.getMotricite());

        fiche.setMotricite(EnumMotricite.FWD);
        assertEquals(EnumMotricite.FWD, fiche.getMotricite());

        fiche.setMotricite(EnumMotricite.RWD);
        assertEquals(EnumMotricite.RWD, fiche.getMotricite());
    }

    @Test
    public void testSetPoidsVide() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec un poids positif
        fiche.setPoidsVide(100);
        assertEquals(100, fiche.getPoidsVide());

        // Test avec un poids null
        fiche.setPoidsVide(0);
        assertEquals(0, fiche.getPoidsVide());

        // Test avec un poids négatif
        fiche.setPoidsVide(-100);
        assertEquals(0, fiche.getPoidsVide());
    }

    @Test
    public void testSetTailleReservoire() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec une valeur valide
        fiche.setTailleReservoire(50);
        assertEquals(50, fiche.getTailleReservoire());

        // Test avec une valeur inférieure à la limite
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            fiche.setTailleReservoire(29);
        });
        assertEquals("Taille du réservoir doit être entre 30 et 100 litres", exception.getMessage());

        // Test avec une valeur supérieure à la limite
        exception = assertThrows(IllegalArgumentException.class, () -> {
            fiche.setTailleReservoire(101);
        });
        assertEquals("Taille du réservoir doit être entre 30 et 100 litres", exception.getMessage());
    }


    @Test
    public void testSetCylindree() throws CylindreeErreurException, NbChevauxErreurException, NbCylindreException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec une valeur valide
        fiche.setCylindree(2.0f);
        assertEquals(2.0f, fiche.getCylindree(), 0.01);

        // Test avec une valeur inférieure à la limite
        Exception exception = assertThrows(CylindreeErreurException.class, () -> {
            fiche.setCylindree(0.9f);
        });

        // Test avec une valeur supérieure à la limite
        exception = assertThrows(CylindreeErreurException.class, () -> {
            fiche.setCylindree(8.1f);
        });
    }

    @Test
    public void testSetNbChevaux() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec une valeur valide
        try {
            fiche.setNbChevaux(100);
            assertEquals(100, fiche.getNbChevaux());
        } catch (NbChevauxErreurException e) {
            fail("Aucune exception ne doit être levé");
        }

        // Test avec une valeur inférieure à la limite
        Exception exception = assertThrows(NbChevauxErreurException.class, () -> {
            fiche.setNbChevaux(49);
        });

        // Test avec une valeur supérieure à la limite
        exception = assertThrows(NbChevauxErreurException.class, () -> {
            fiche.setNbChevaux(2000);
        });
    }


    @Test
    public void testSetNbCylindre() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec une valeur valide
        try {
            fiche.setNbCylindre(6);
            assertEquals(6, fiche.getNbCylindre());
        } catch (NbCylindreException e) {
            fail("Aucune exception ne doit être levé");
        }

        // Test avec une valeur inférieure à la limite
        Exception exception = assertThrows(NbCylindreException.class, () -> {
            fiche.setNbCylindre(2);
        });

        // Test avec une valeur supérieure à la limite
        exception = assertThrows(NbCylindreException.class, () -> {
            fiche.setNbCylindre(13);
        });
    }

    @Test
    public void testSetTurbo() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec la valeur true
        fiche.setTurbo(true);
        assertTrue(fiche.isTurbo());

        // Test avec la valeur false
        fiche.setTurbo(false);
        assertFalse(fiche.isTurbo());
    }

    @Test
    public void testSetCouple() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, AutreElementRelationPresentException {
        FicheTechnique fiche = new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        );

        // Test avec une valeur valide
        try {
            fiche.setCouple(500);
            assertEquals(500, fiche.getCouple());
        } catch (CoupleErreurException e) {
            fail("Aucune exception ne doit être levé");
        }

        // Test avec une valeur inférieure à la limite
        Exception exception = assertThrows(CoupleErreurException.class, () -> {
            fiche.setCouple(199);
        });

        // Test avec une valeur supérieure à la limite
        exception = assertThrows(CoupleErreurException.class, () -> {
            fiche.setCouple(1001);
        });
    }
}


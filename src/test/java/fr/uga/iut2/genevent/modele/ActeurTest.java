package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Acteur;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class ActeurTest {

    @Test
    public void testGetNom() {
        Acteur acteur = new Acteur(
                165513554,
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                LocalDate.of(1974, 2, 26)
        );

        assertEquals("Loeb", acteur.getNom());

        acteur.setNom("loeb");
        assertEquals("Loeb", acteur.getNom());

    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetNomEmpty() {
        Acteur acteur = new Acteur(
                165513554,
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                LocalDate.of(1974, 2, 26)
        );

        acteur.setNom("");
    }

    @Test
    public void testGetPrenom() {
        Acteur acteur = new Acteur(
                165513554,
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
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
                165513554,
                "Loeb",
                "Sebastien",
                799999999,
                "seb.loeb@gmail.com",
                LocalDate.of(1974, 2, 26)
        );

        acteur.setPrenom("");
    }
}

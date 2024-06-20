package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Enum.EnumPoste;
import fr.uga.iut2.genevent.modele.Enum.EnumRefroidissement;
import fr.uga.iut2.genevent.modele.Exception.*;
import org.junit.Test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.Assert.*;

public class VoitureTest {

    @Test
    public void testUUIDUniqueness() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        // On crée une liste de uuids de Voiture
        Set<UUID> uuids = new HashSet<>();
        for (int i = 0; i < 10000; i++) {
            // On crée une boucle de 10 millions d'itérations qui crée un nouvel objet Voiture et s'assure que l'uid de la nouvelle voiture n'existe pas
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
            // Si deux uuid de Voiture sont identiques alors on renvois une erreur à notre test
            assertFalse("UUID non unique", uuids.contains(voiture.getIdVoiture()));
            uuids.add(voiture.getIdVoiture());
        }
    }

    @Test
    public void testSetNom() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        // Création d'une nouvelle instance de Voiture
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

        // Définition d'un nouveau nom pour la voiture
        String nouveauNom = "Ferrari";
        voiture.setNom(nouveauNom);

        // Vérification que le nom de la voiture a bien été mis à jour
        assertEquals("Le nom de la voiture n'a pas été correctement mis à jour", nouveauNom, voiture.getNom());
    }

    @Test
    public void testGestionActeurs() throws NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException, PoidsVideException {
        // Création d'une nouvelle instance de Voiture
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

       voiture.addActeur(utilisateur);

       assertTrue(voiture.getActeurs().contains(utilisateur));

        assertEquals(voiture, utilisateur.getVoiture());

        //Test cardinalité acteu
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            voiture.enleveActeur(utilisateur);
        });

        voiture.addActeur(utilisateur1);

        voiture.addActeur(utilisateur);

        voiture.enleveActeur(utilisateur);

        assertFalse(voiture.getActeurs().contains(utilisateur));

        voiture.addActeur(utilisateur);


        assertTrue(voiture.getActeurs().contains(utilisateur1));

        assertEquals(voiture, utilisateur1.getVoiture());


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
        voiture1.addActeur(utilisateur);

        assertFalse(voiture.getActeurs().contains(utilisateur));

        Acteur utilisateur2 = new Acteur(
                "Loeb",
                "Paul",
                123456789,
                "seb.loeb@gmail.com",
                EnumPoste.Mecanicien,
                LocalDate.of(1974, 2, 26)
        );

        exception = assertThrows(IllegalArgumentException.class, () -> {
            voiture.addActeur(utilisateur2);
        });




    }
    
}

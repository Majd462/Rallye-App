package fr.uga.iut2.genevent.modele;

import fr.uga.iut2.genevent.modele.Enum.EnumMotricite;
import fr.uga.iut2.genevent.modele.Exception.*;
import org.junit.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.Assert.*;

public class VoitureTest {

    @Test
    public void testUUIDUniqueness() throws AutreElementRelationPresentException, NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException {
        // On crée une liste de uuids de Voiture
        Set<UUID> uuids = new HashSet<>();
        for (int i = 0; i < 10000; i++) {
            // On crée une boucle de 10 millions d'itérations qui crée un nouvel objet Voiture et s'assure que l'uid de la nouvelle voiture n'existe pas
            Voiture voiture = new Voiture(
                    "test",
                    null
            );
            // Si deux uuid de Voiture sont identiques alors on renvois une erreur à notre test
            assertFalse("UUID non unique", uuids.contains(voiture.getIdVoiture()));
            uuids.add(voiture.getIdVoiture());
        }
    }

    @Test
    public void testSetNom() throws AutreElementRelationPresentException, NbChevauxErreurException, NbCylindreException, CylindreeErreurException, CoupleErreurException {
        // Création d'une nouvelle instance de Voiture
        Voiture voiture = new Voiture("test", new FicheTechnique(
                EnumMotricite.AWD,
                1500,
                50,
                2.0f,
                150,
                4,
                true,
                300,
                null
        ));

        // Définition d'un nouveau nom pour la voiture
        String nouveauNom = "Ferrari";
        voiture.setNom(nouveauNom);

        // Vérification que le nom de la voiture a bien été mis à jour
        assertEquals("Le nom de la voiture n'a pas été correctement mis à jour", nouveauNom, voiture.getNom());
    }
    
}

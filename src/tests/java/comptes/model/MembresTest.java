package comptes.model;


import fr.univlille.iut.r304.comptes.model.Depensable;
import fr.univlille.iut.r304.comptes.model.GestionComptes;
import fr.univlille.iut.r304.comptes.model.Participant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MembresTest {
    GestionComptes<Depensable> gestionComptes;

    @BeforeEach
    void setUp() {
        gestionComptes = new GestionComptes<>();
    }

    @Test
    void liste_est_vide() {
        assertTrue(gestionComptes.getParticipants().isEmpty());
    }

    @Test
    void ajout_membre() {
        gestionComptes.ajouterMembre("Alice");
        for(Participant<Depensable> participant : gestionComptes.getParticipants()) {
            assertEquals("Alice", participant.getNom());
        }
    }

    @Test
    void ajouts_plusieurs_membres() {
        ArrayList<String> liste = new ArrayList<>();
        liste.add("Alice");
        liste.add("Bob");
        gestionComptes.ajouterMembre(liste);
        List<Participant<Depensable>> p = gestionComptes.getParticipants();
        assertEquals("Alice", p.get(0).getNom());
        assertEquals("Bob", p.get(1).getNom());
    }

    @Test
    void enlever_membre() {
        gestionComptes.ajouterMembre("Alice");
        gestionComptes.enleverMembre("Alice");
        assertTrue(gestionComptes.getParticipants().isEmpty());
    }
}

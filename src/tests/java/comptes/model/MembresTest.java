package comptes.model;


import fr.univlille.iut.r304.comptes.model.Membres;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MembresTest {
    Membres membres;

    @BeforeEach
    void setUp() {
        membres = new Membres();
    }

    @Test
    void liste_est_vide() {
        assertTrue(membres.getListe().isEmpty());
    }

    @Test
    void ajout_membre() {
        membres.ajouterMembre("Alice");
        assertTrue(membres.getListe().contains("Alice"));
    }

    @Test
    void ajouts_plusieurs_membres() {
        ArrayList<String> liste = new ArrayList<>();
        liste.add("Alice");
        liste.add("Bob");
        membres.ajouterMembre(liste);
        assertTrue(membres.getListe().contains("Alice"));
        assertTrue(membres.getListe().contains("Bob"));
    }

    @Test
    void enlever_membre() {
        membres.ajouterMembre("Alice");
        membres.enleverMembre("Alice");
        assertTrue(membres.getListe().isEmpty());
    }
}

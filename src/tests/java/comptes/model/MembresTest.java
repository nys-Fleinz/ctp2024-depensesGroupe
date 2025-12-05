package comptes.model;


import fr.univlille.iut.r304.comptes.model.Membres;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    void enlever_membre() {
        membres.ajouterMembre("Alice");
        membres.enleverMembre("Alice");
        assertTrue(membres.getListe().isEmpty());
    }
}

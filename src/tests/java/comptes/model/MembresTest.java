package comptes.model;


import fr.univlille.iut.r304.comptes.model.Membres;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MembresTest {

    @Test
    void liste_est_vide() {
        Membres membres = new Membres();
        assertTrue(membres.getListe().isEmpty());
    }

    @Test
    void ajout_membre() {
        Membres membres = new Membres();
        membres.ajouterMembre("Alice");
        assertTrue(membres.getListe().contains("Alice"));
    }
}

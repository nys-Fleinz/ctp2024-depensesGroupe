package comptes.model;

import fr.univlille.iut.r304.comptes.model.Solde;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SoldeTest {
    Solde solde;

    @BeforeEach
    void setUp() {
        solde = new Solde(0);
    }

    @Test
    void solde_est_initialise() {
        assertNotNull(solde);
    }

    @Test
    void solde_est_bonne_somme_init() {
        assertEquals(0, solde.getSolde());
    }

    @Test
    void solde_est_bonne_somme_ajout() {
        solde.setSolde(100);
        assertEquals(100, solde.getSolde());
    }
}

package src;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

/**
 * Tests d'intégration de la classe {@link PieceHopital}.
 */
public class PieceHopitalTest {

    /**
     * Crée un hôpital avec un chronomètre démarré et des réponses simulées.
     *
     * @param chrono chronomètre du test
     * @param reponses les lignes tapées par le joueur
     * @return la pièce prête à être jouée
     */
    private PieceHopital creerHopital(Chronometre chrono, String reponses) {
        chrono.demarrer();
        return new PieceHopital(chrono, new Scanner(reponses));
    }

    /** Vérifie que les bonnes réponses terminent le niveau. */
    @Test
    void testHopitalComplet() {
        PieceHopital hopital = creerHopital(new Chronometre(100), "34\n5\n345\n");

        hopital.jouerNiveau();

        assertTrue(hopital.estTerminee());
    }

    /** Vérifie que les erreurs font perdre du temps. */
    @Test
    void testHopitalAvecErreurs() {
        Chronometre chrono = new Chronometre(100);
        PieceHopital hopital = creerHopital(chrono, "12\n34\n2\n5\n123\n345\n");

        hopital.jouerNiveau();

        assertTrue(hopital.estTerminee());
        assertTrue(chrono.tempsRestant() <= 70);
    }

    /** Vérifie que le niveau n'est pas terminé quand le temps est écoulé. */
    @Test
    void testGameOver() {
        Chronometre chrono = new Chronometre(100);
        PieceHopital hopital = creerHopital(chrono, "");
        chrono.ajouterMalus(100);

        hopital.jouerNiveau();

        assertFalse(hopital.estTerminee());
        assertTrue(chrono.estTermine());
    }

    /** Vérifie qu'un niveau terminé ne se rejoue pas. */
    @Test
    void testHopitalDejaTermine() {
        PieceHopital hopital = creerHopital(new Chronometre(100), "34\n5\n345\n");

        hopital.jouerNiveau();
        hopital.jouerNiveau();

        assertTrue(hopital.estTerminee());
    }
}
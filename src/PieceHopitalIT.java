package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Tests d'intégration du niveau Hôpital.
 */
public class PieceHopitalIT {

    /**
     * Simule le clavier : chaque lecture ne renvoie qu'une seule ligne.
     * Sans cela, le Scanner de la première énigme avale toutes les réponses.
     */
    private void simulerReponses(String reponses, Runnable action) {
        InputStream entreeOriginale = System.in;
        String[] lignes = reponses.split("\n");

        InputStream clavier = new InputStream() {
            private int suivante = 0;

            @Override
            public int read() {
                throw new UnsupportedOperationException();
            }

            @Override
            public int read(byte[] tampon, int debut, int longueur) {
                if (suivante >= lignes.length) {
                    return -1;
                }
                byte[] ligne = (lignes[suivante++] + "\n")
                        .getBytes(StandardCharsets.UTF_8);
                System.arraycopy(ligne, 0, tampon, debut, ligne.length);
                return ligne.length;
            }
        };

        try {
            System.setIn(clavier);
            action.run();
        } finally {
            System.setIn(entreeOriginale);
        }
    }

    private Chronometre nouveauChrono() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        return chrono;
    }

    @Test
    void testHopitalComplet() {
        PieceHopital hopital = new PieceHopital(nouveauChrono());

        simulerReponses("34\n5\n345\n", hopital::jouerNiveau);

        assertTrue(hopital.estTerminee());
    }

    @Test
    void testHopitalAvecErreurs() {
        Chronometre chrono = nouveauChrono();
        PieceHopital hopital = new PieceHopital(chrono);

        simulerReponses("12\n34\n2\n5\n123\n345\n", hopital::jouerNiveau);

        assertTrue(hopital.estTerminee());
        assertTrue(chrono.tempsRestant() <= 70);
    }

    @Test
    void testGameOver() {
        Chronometre chrono = nouveauChrono();
        chrono.ajouterMalus(100);
        PieceHopital hopital = new PieceHopital(chrono);

        hopital.jouerNiveau();

        assertFalse(hopital.estTerminee());
        assertTrue(chrono.estTermine());
    }

    @Test
    void testHopitalDejaTermine() {
        PieceHopital hopital = new PieceHopital(nouveauChrono());

        simulerReponses("34\n5\n345\n", hopital::jouerNiveau);
        assertTrue(hopital.estTerminee());

        hopital.jouerNiveau();
        assertTrue(hopital.estTerminee());
    }
}


package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.nio.charset.StandardCharsets;

/**
 *
 *
 * PieceHopitalIT
 */
public class PieceHopitalIT {

    private void simulerReponses(String reponses, Runnable action) {
        InputStream entreeOriginale = System.in;

        try (PipedInputStream entree = new PipedInputStream();
             PipedOutputStream sortie = new PipedOutputStream(entree)) {

            System.setIn(entree);

            Thread joueur = new Thread(() -> {
                try {
                    for (String reponse : reponses.split("\n")) {
                        sortie.write(
                            (reponse + "\n").getBytes(StandardCharsets.UTF_8)
                        );
                        sortie.flush();

                        // Laisse chaque énigme lire sa réponse
                        Thread.sleep(200);
                    }
                } catch (IOException | InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            joueur.start();
            action.run();
            joueur.join();

        } catch (IOException | InterruptedException e) {
            fail("Erreur pendant la simulation : " + e.getMessage());
        } finally {
            System.setIn(entreeOriginale);
        }
    }

    @Test
    void testHopitalComplet() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        PieceHopital hopital = new PieceHopital(chrono);

        simulerReponses("34\n5\n345\n",
            () -> hopital.jouerNiveau());

        assertTrue(hopital.estTerminee());
    }

    @Test
    void testHopitalAvecErreurs() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        PieceHopital hopital = new PieceHopital(chrono);

        simulerReponses("12\n34\n2\n5\n123\n345\n",
            () -> hopital.jouerNiveau());

        assertTrue(hopital.estTerminee());
        assertTrue(chrono.tempsRestant() <= 70);
    }

    @Test
    void testGameOver() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        chrono.ajouterMalus(100);

        PieceHopital hopital = new PieceHopital(chrono);

        hopital.jouerNiveau();

        assertFalse(hopital.estTerminee());
        assertTrue(chrono.estTermine());
    }

    @Test
    void testHopitalDejaTermine() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        PieceHopital hopital = new PieceHopital(chrono);

        simulerReponses("34\n5\n345\n",
            () -> hopital.jouerNiveau());

        assertTrue(hopital.estTerminee());

        hopital.jouerNiveau();

        assertTrue(hopital.estTerminee());
    }
}

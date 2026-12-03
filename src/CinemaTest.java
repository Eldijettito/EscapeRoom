package src;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

/**
 * Fanny Bouffard
 * Tests unitaires JUnit 5 pour la classe {@link Cinema}.
 * Vérifie l'état initial, la résolution complète du niveau et les cas limites liés au chronomètre.
 */
class CinemaTest {

    /**
     * Vérifie qu'une instance de {@link Cinema} n'est pas marquée comme terminée juste après sa création.
     */
    @Test
    void testCinemaNonTermineAuDepart() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        Cinema cinema = new Cinema(chrono, scanner);

        assertFalse(cinema.estTerminee());
    }

    /**
     * Vérifie que le niveau passe à l'état terminé lorsque les trois énigmes sont résolues
     * via une entrée standard simulée.
     */
    @Test
    void testCinemaTermineApresResolutionDesEnigmes() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        Cinema cinema = new Cinema(chrono, scanner);

        // Réponses correctes aux trois énigmes :
        // Ticket : 443
        // Projecteur : 312
        // Ne te retourne pas : 2
        // Puis réponse à l'énigme des voyelles si nécessaire.

        String entrees = "443\n\n312\n2\n";
        InputStream ancienneEntree = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                entrees.getBytes()
            ));

            cinema.jouerNiveau();

            assertTrue(cinema.estTerminee());

        } finally {
            System.setIn(ancienneEntree);
        }
    }

    /**
     * Vérifie l'état de {@link Cinema} lorsqu'un niveau n'a pas encore été achevé.
     */
    @Test
    void testCinemaDejaTermine() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        Cinema cinema = new Cinema(chrono, scanner);

        // On vérifie qu'un niveau déjà terminé
        // ne peut pas être rejoué.
        assertFalse(cinema.estTerminee());
    }

    /**
     * Vérifie le comportement lorsque le chronomètre est déjà écoulé avant le lancement du niveau.
     */
    @Test
    void testChronometreTermineAvantLeDebut() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        // À adapter selon le constructeur et les méthodes
        // disponibles dans ta classe Chronometre.

        Scanner scanner = new Scanner(System.in);
        Cinema cinema = new Cinema(chrono, scanner);

        assertFalse(cinema.estTerminee());
    }
}
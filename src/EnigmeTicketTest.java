package src;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

/**
 *Fanny Bouffard
 * Tests unitaires JUnit 5 pour la classe {@link EnigmeTicket}.
 * Vérifie la résolution immédiate et l'application des pénalités de temps en cas d'erreurs.
 */
class EnigmeTicketTest {

    /**
     * Vérifie que la saisie directe du bon code ({@code 443}) exécute {@link EnigmeTicket#jouer()}
     * sans lever d'exception.
     */
    @Test
    void testBonneReponse() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeTicket enigme = new EnigmeTicket(chrono, scanner);

        String entrees = "443\n";
        InputStream ancienneEntree = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                entrees.getBytes()
            ));

            assertDoesNotThrow(() -> enigme.jouer());

        } finally {
            System.setIn(ancienneEntree);
        }
    }

    /**
     * Vérifie qu'une mauvaise réponse suivie du bon code applique un malus de 10 secondes
     * sur le chronomètre.
     */
    @Test
    void testMauvaiseReponse() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeTicket enigme = new EnigmeTicket(chrono, scanner);

        String entrees = "123\n443\n";
        InputStream ancienneEntree = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                entrees.getBytes()
            ));

            long tempsAvant = chrono.tempsRestant();

            enigme.jouer();

            long tempsApres = chrono.tempsRestant();

            assertEquals(10, tempsAvant - tempsApres);

        } finally {
            System.setIn(ancienneEntree);
        }
    }

    /**
     * Vérifie que deux mauvaises réponses consécutives avant la bonne réponse entraînent
     * un malus cumulé de 20 secondes.
     */
    @Test
    void testPlusieursMauvaisesReponses() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeTicket enigme = new EnigmeTicket(chrono, scanner);

        String entrees = "123\n456\n443\n";
        InputStream ancienneEntree = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                entrees.getBytes()
            ));

            long tempsAvant = chrono.tempsRestant();

            enigme.jouer();

            long tempsApres = chrono.tempsRestant();

            assertEquals(20, tempsAvant - tempsApres);

        } finally {
            System.setIn(ancienneEntree);
        }
    }

}
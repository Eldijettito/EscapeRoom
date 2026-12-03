package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

/**
 * Fanny Bouffard
 * Tests unitaires JUnit 5 pour la classe {@link EnigmeProjecteur}.
 * Vérifie la résolution de l'énigme, les malus de temps en cas d'erreur et l'utilisation de la lampe.
 */
class EnigmeProjecteurTest {

    /**
     * Vérifie que l'allumage de la lampe suivi de la combinaison {@code 312} exécute
     * {@link EnigmeProjecteur#jouer()} sans lever d'exception.
     */
    @Test
    void testBonneReponse() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeProjecteur enigme = new EnigmeProjecteur(chrono, scanner);

        String entrees = "\n312\n";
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
     * Vérifie qu'une combinaison erronée suivie de {@code 312} applique un malus de 10 secondes
     * sur le chronomètre.
     */
    @Test
    void testMauvaiseReponse() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner =new Scanner(System.in);
        EnigmeProjecteur enigme = new EnigmeProjecteur(chrono, scanner);

        String entrees = "\n123\n312\n";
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
     * Vérifie que deux mauvaises combinaisons consécutives avant {@code 312} entraînent
     * un malus cumulé de 20 secondes.
     */
    @Test
    void testPlusieursMauvaisesReponses() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeProjecteur enigme = new EnigmeProjecteur(chrono, scanner);

        String entrees = "\n123\n456\n312\n";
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

    /**
     * Vérifie l'exécution de {@link EnigmeProjecteur#jouer()} lors de l'utilisation de la lampe
     * torche (la consommation de batterie de 100 % à 90 % étant reflétée dans l'affichage console).
     */
    @Test
    void testBatterieInitiale() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeProjecteur enigme = new EnigmeProjecteur(chrono, scanner);

        String entrees = "\n312\n";
        InputStream ancienneEntree = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                entrees.getBytes()
            ));

            enigme.jouer();

            // La batterie passe de 100 % à 90 %.
            // Cette vérification se fait indirectement
            // via l'affichage dans la console.
            assertDoesNotThrow(() -> enigme.jouer());

        } finally {
            System.setIn(ancienneEntree);
        }
    }
}
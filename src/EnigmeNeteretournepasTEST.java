package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

/**
 * Fanny Bouffard
 * Tests unitaires JUnit 5 pour la classe {@link EnigmeNeTeRetournePas}.
 * Vérifie la résolution directe, les pénalités de temps et la sous-énigme des voyelles.
 */
class EnigmeNeTeRetournePasTest {

    /**
     * Vérifie que le choix {@code 2} résout immédiatement l'énigme sans lever d'exception.
     */
    @Test
    void testResolutionDirecte() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        Scanner scanner = new Scanner(System.in);
        EnigmeNeTeRetournePas enigme = new EnigmeNeTeRetournePas(chrono, scanner);

        String entrees = "2\n";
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
     * Vérifie que le choix {@code 1} (se retourner) applique un malus de 10 secondes avant
     * de résoudre l'énigme avec le choix {@code 2}.
     */
    @Test
    void testChoixSeRetournerAppliqueMalus() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        EnigmeNeTeRetournePas enigme = new EnigmeNeTeRetournePas(chrono, new Scanner(System.in));

        String entrees = "1\n2\n";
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
     * Vérifie que le choix {@code 3} suivi d'une bonne réponse ({@code 9}) à la sous-énigme
     * n'applique pas de malus et permet ensuite de résoudre l'énigme avec {@code 2}.
     */
    @Test
    void testSousEnigmeVoyellesBonneReponse() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        EnigmeNeTeRetournePas enigme = new EnigmeNeTeRetournePas(chrono, new Scanner(System.in));

        String entrees = "3\n9\n2\n";
        InputStream ancienneEntree = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                entrees.getBytes()
            ));

            long tempsAvant = chrono.tempsRestant();

            enigme.jouer();

            long tempsApres = chrono.tempsRestant();

            assertEquals(0, tempsAvant - tempsApres);

        } finally {
            System.setIn(ancienneEntree);
        }
    }

    /**
     * Vérifie qu'une mauvaise réponse à la sous-énigme des voyelles après le choix {@code 3}
     * applique un malus de 10 secondes.
     */
    @Test
    void testSousEnigmeVoyellesMauvaiseReponse() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        EnigmeNeTeRetournePas enigme = new EnigmeNeTeRetournePas(chrono, new Scanner(System.in));

        String entrees = "3\n5\n2\n";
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
}
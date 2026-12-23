package src;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires JUnit de la classe {@link Foret}.
 *
 * @author Ramy Djama
 * @version 1.0
 * @see Foret
 */
public class ForetTest {

    /**
     * Vérifie que la forêt est une {@link Piece} et qu'elle est {@link Jouable}.
     */
    @Test
    void testForetEstUnePieceJouable() {
        Object foret = new Foret(new Chronometre(600), new Scanner(""));

        assertTrue(foret instanceof Piece);
        assertTrue(foret instanceof Jouable);
    }

    /**
     * Vérifie que le constructeur enregistre le chronomètre reçu.
     *
     * @throws Exception si l'attribut est introuvable ou inaccessible
     */
    @Test
    void testConstructeurEnregistreLeChronometre() throws Exception {
        Chronometre chrono = new Chronometre(600);
        Foret foret = new Foret(chrono, new Scanner(""));

        Field champ = Foret.class.getDeclaredField("chrono");
        champ.setAccessible(true);
        assertTrue(champ.get(foret) == chrono);
    }

    /**
     * Vérifie que le constructeur crée l'énigme finale.
     *
     * @throws Exception si l'attribut est introuvable ou inaccessible
     */
    @Test
    void testConstructeurCreeLEnigme() throws Exception {
        Foret foret = new Foret(new Chronometre(600), new Scanner(""));

        Field champ = Foret.class.getDeclaredField("enigmeFinale");
        champ.setAccessible(true);
        assertTrue(champ.get(foret) != null);
    }

    /**
     * Vérifie le contenu de la description du niveau.
     */
    @Test
    void testAfficherDescription() {
        Foret foret = new Foret(new Chronometre(600), new Scanner(""));
        PrintStream sortieOriginale = System.out;
        ByteArrayOutputStream sortie = new ByteArrayOutputStream();

        System.setOut(new PrintStream(sortie));
        foret.afficherDescription();
        System.setOut(sortieOriginale);

        String texte = sortie.toString();
        assertTrue(texte.contains("NIVEAU 6 : LE DERNIER SOUVENIR"));
        assertTrue(texte.contains("Cinq lieux. Cinq souvenirs. Une seule issue..."));
    }

    /**
     * Vérifie que le niveau n'est pas terminé au départ.
     */
    @Test
    void testNonTermineeAuDepart() {
        Foret foret = new Foret(new Chronometre(600), new Scanner(""));

        assertTrue(!foret.estTerminee());
    }
}
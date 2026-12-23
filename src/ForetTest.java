package src;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ForetTest {

    private Chronometre chrono;
    private Foret foret;
    private PrintStream sortieOriginale;
    private ByteArrayOutputStream sortie;

    @BeforeEach
    void setUp() {
        chrono = new Chronometre(600);
        chrono.demarrer();
        foret = new Foret(chrono, new Scanner(""));

        sortieOriginale = System.out;
        sortie = new ByteArrayOutputStream();
        System.setOut(new PrintStream(sortie));
    }

    @AfterEach
    void tearDown() {
        System.setOut(sortieOriginale);
    }

    @Test
    void testForetEstUnePieceJouable() {
        Object objet = foret;
        assertTrue(objet instanceof Piece);
        assertTrue(objet instanceof Jouable);
    }

    @Test
    void testConstructeurEnregistreLeChronometre() throws Exception {
        Field champ = Foret.class.getDeclaredField("chrono");
        champ.setAccessible(true);
        assertTrue(champ.get(foret) == chrono);
    }

    @Test
    void testConstructeurCreeLEnigme() throws Exception {
        Field champ = Foret.class.getDeclaredField("enigmeFinale");
        champ.setAccessible(true);
        assertTrue(champ.get(foret) != null);
    }

    @Test
    void testAfficherDescription() {
        foret.afficherDescription();
        String texte = sortie.toString();

        assertTrue(texte.contains("NIVEAU 6 : LE DERNIER SOUVENIR"));
        assertTrue(texte.contains("Cinq lieux. Cinq souvenirs. Une seule issue..."));
    }

    @Test
    void testNonTermineeAuDepart() {
        assertTrue(!foret.estTerminee());
    }
}
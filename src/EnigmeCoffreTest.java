package src;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
/**
 * Tests unitaires de l'énigme {@link EnigmeCoffre}.
 * <p>
 * Les saisies du joueur sont simulées en remplaçant {@code System.in}, et les
 * messages affichés sont récupérés en remplaçant {@code System.out}. Les tests
 * vérifient que seul le bon code ouvre le coffre, et que les codes erronés
 * ou mal formés sont refusés.
 *
 * @author Bryann Levarlet
 */
class EnigmeCoffreTest {

   /**
     * Joue l'énigme en simulant une saisie au clavier et renvoie ce qui a été affiché.
     * <p>
     * Si l'énigme redemande un code alors qu'il n'y a plus de saisie
     * (cas d'un mauvais code), l'exception {@link NoSuchElementException}
     * est attendue et ignorée. L'entrée et la sortie standard d'origine sont
     * toujours restaurées à la fin.
     *
     * @param saisie le texte tapé par le joueur (une seule ligne)
     * @return l'ensemble des messages affichés pendant l'énigme
     */
    private String jouerAvec(String saisie) {
        InputStream ancienneEntree = System.in;
        PrintStream ancienneSortie = System.out;
        ByteArrayOutputStream sortie = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream((saisie + "\n").getBytes()));
            System.setOut(new PrintStream(sortie, true));
            new EnigmeCoffre(null, new Scanner(System.in)).jouer();
        } catch (NoSuchElementException e) {
            // Normal : mauvais code, l'énigme redemande et il n'y a plus de saisie.
        } finally {
            System.setIn(ancienneEntree);
            System.setOut(ancienneSortie);
        }
        return sortie.toString();
    }
    /**
     * Vérifie que le code {@code 7359} ouvre le coffre et donne
     * la grande clé de la porte de sortie.
     */
    @Test
    void le_code_7352_est_le_bon_code() {
        String affichage = jouerAvec("7352");

        assertTrue(affichage.contains("Le coffre s'ouvre"));
        assertTrue(affichage.contains("grande clé de la porte de sortie"));
    }
     /**
     * Vérifie qu'aucun autre code n'ouvre le coffre : codes totalement faux,
     * codes proches du bon (un chiffre faux, un chiffre en trop ou en moins,
     * espaces intercalés), lettres et saisie vide. Chaque saisie doit afficher
     * un message d'échec sans donner la clé.
     */
    @Test
    void aucun_autre_code_nouvre_le_coffre() {
        String[] mauvaisCodes = { "0000", "1234", "7359", "7350", "2537", "735", "73520", "7 3 5 2", "abcd", "" };

        for (String code : mauvaisCodes) {
            String affichage = jouerAvec(code);

            assertFalse(affichage.contains("Le coffre s'ouvre"),
                    "Le code \"" + code + "\" ne devrait pas ouvrir le coffre");
            assertFalse(affichage.contains("grande clé de la porte de sortie"),
                    "Le code \"" + code + "\" ne devrait pas donner la clé de sortie");
            assertTrue(affichage.contains("Bip rouge"),
                    "Le code \"" + code + "\" devrait afficher un échec");
        }
    }
}

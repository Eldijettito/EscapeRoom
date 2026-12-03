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
 * Tests unitaires de l'énigme {@link EnigmeLit}.
 * <p>
 * Les saisies du joueur sont simulées en remplaçant {@code System.in}, et les
 * messages affichés sont récupérés en remplaçant {@code System.out}. Les tests
 * vérifient les deux choix possibles (le lit et le squelette) ainsi que le
 * refus des saisies invalides.
 *
 * @author Bryann Levarlet
 */
class EnigmeLitTest {
/**
     * Joue l'énigme en simulant une saisie au clavier et renvoie ce qui a été affiché.
     * <p>
     * Si l'énigme n'est pas terminée, elle redemande un choix alors qu'il n'y a
     * plus de saisie : l'exception {@link NoSuchElementException} est alors
     * attendue et ignorée. L'entrée et la sortie standard d'origine sont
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
            new EnigmeLit(null, new Scanner(System.in)).jouer();
        } catch (NoSuchElementException e) {
            // Normal : l'énigme n'est pas terminée, elle redemande un choix et il n'y a plus de saisie.
        } finally {
            System.setIn(ancienneEntree);
            System.setOut(ancienneSortie);
        }
        return sortie.toString();
    }
     /**
     * Vérifie que toute saisie autre que {@code 1} ou {@code 2} (autres chiffres,
     * lettre, saisie trop longue ou vide) affiche « Choix invalide » sans fouiller
     * le lit, sans examiner le squelette et sans débloquer le chiffre.
     */
    @Test
    void un_autre_choix_que_1_ou_2_ne_declenche_aucune_action() {
        String[] autresChoix = { "0", "3", "4", "5", "6", "7", "8", "9", "a", "12", "" };

        for (String choix : autresChoix) {
            String affichage = jouerAvec(choix);

            assertTrue(affichage.contains("Choix invalide"),
                    "\"" + choix + "\" devrait afficher 'Choix invalide'");
            assertFalse(affichage.contains("[LEURRE]"),
                    "\"" + choix + "\" ne devrait pas fouiller le lit");
            assertFalse(affichage.contains("Vous vous accroupissez"),
                    "\"" + choix + "\" ne devrait pas examiner le squelette");
            assertFalse(affichage.contains("Chiffre débloqué"),
                    "\"" + choix + "\" ne devrait pas débloquer le chiffre");
        }
    }
     /**
     * Vérifie que le choix {@code 1} fouille le lit : le message du leurre
     * s'affiche et aucun chiffre n'est débloqué.
     */
    @Test
    void choix_1_fouille_le_lit_sans_debloquer_le_chiffre() {
        String affichage = jouerAvec("1");

        assertTrue(affichage.contains("[LEURRE]"));
        assertFalse(affichage.contains("Chiffre débloqué"));
    }
     /**
     * Vérifie que le choix {@code 2} examine le squelette et débloque
     * le chiffre {@code 3}.
     */
    @Test
    void choix_2_examine_le_squelette_et_debloque_le_chiffre() {
        String affichage = jouerAvec("2");

        assertTrue(affichage.contains("Vous vous accroupissez"));
        assertTrue(affichage.contains("Chiffre débloqué : [ 3 ]"));
    }
}
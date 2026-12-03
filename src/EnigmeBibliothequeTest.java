package src;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;
import java.util.Scanner;
/**
 * Tests unitaires de l'énigme {@link EnigmeBibliotheque}.
 * <p>
 * Les saisies du joueur sont simulées en remplaçant {@code System.in}, et les
 * messages affichés sont récupérés en remplaçant {@code System.out}. Les tests
 * vérifient la bonne réponse, les mauvaises réponses et le refus des chiffres romains.
 *
 * @author Bryann Levarlet
 */
class EnigmeBibliothequeTest {

    /**
     * Joue l'énigme en simulant une saisie au clavier et renvoie ce qui a été affiché.
     * <p>
     * Si l'énigme redemande une réponse alors qu'il n'y a plus de saisie
     * (cas d'une mauvaise réponse), l'exception {@link NoSuchElementException}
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
            new EnigmeBibliotheque(null, new Scanner(System.in)).jouer();
        } catch (NoSuchElementException e) {
            // Normal : mauvaise réponse, l'énigme redemande et il n'y a plus de saisie.
        } finally {
            System.setIn(ancienneEntree);
            System.setOut(ancienneSortie);
        }
        return sortie.toString();
    }
    /**
     * Vérifie que la réponse {@code 3} résout l'énigme : le tiroir secret
     * s'ouvre et révèle le chiffre {@code 5} ainsi que la petite clé rouillée.
     */
    @Test
    void trois_est_la_bonne_reponse() {
        String affichage = jouerAvec("3");

        assertTrue(affichage.contains("tiroir secret"));
        assertTrue(affichage.contains("[ 5 ]"));
        assertTrue(affichage.contains("petite clé rouillée"));
    }
    /**
     * Vérifie qu'aucun chiffre de 0 à 9, hormis {@code 3}, ne résout l'énigme :
     * le tiroir ne s'ouvre pas et un message d'échec est affiché.
     */
    @Test
    void aucun_autre_chiffre_nest_la_bonne_reponse() {
        for (int chiffre = 0; chiffre <= 9; chiffre++) {
            if (chiffre != 3) {
                String affichage = jouerAvec(String.valueOf(chiffre));

                assertFalse(affichage.contains("tiroir secret"),
                        "Le chiffre " + chiffre + " ne devrait pas ouvrir le tiroir");
                assertTrue(affichage.contains("Ce n'est pas la bonne réponse"),
                        "Le chiffre " + chiffre + " devrait afficher un échec");
            }
        }
    }
    /**
     * Vérifie que la réponse écrite en chiffres romains ({@code III})
     * n'est pas acceptée : seule la saisie {@code 3} ouvre le tiroir.
     */
    @Test
    void les_chiffres_romains_ne_sont_pas_acceptes() {
        assertFalse(jouerAvec("III").contains("tiroir secret"));
    }
}
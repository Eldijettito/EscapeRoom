package src;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
/**
 * Tests unitaires de l'énigme {@link EnigmeMorse}.
 * <p>
 * Les saisies du joueur sont simulées en remplaçant {@code System.in}, et les
 * messages affichés sont récupérés en remplaçant {@code System.out}. Les tests
 * vérifient que seule la réponse {@code 7} est validée par le terminal.
 *
 * @author Bryann Levarlet
 */
class EnigmeMorseTest {
/**
     * Joue l'énigme en simulant une réponse au clavier et renvoie ce qui a été affiché.
     * <p>
     * L'énigme ne lit qu'une seule ligne, il n'y a donc pas besoin de gérer
     * une exception de saisie manquante. L'entrée et la sortie standard
     * d'origine sont toujours restaurées à la fin.
     *
     * @param reponse le texte tapé par le joueur (une seule ligne)
     * @return l'ensemble des messages affichés pendant l'énigme
     */
    private String jouerAvec(String reponse) {
        InputStream ancienneEntree = System.in;
        PrintStream ancienneSortie = System.out;
        ByteArrayOutputStream sortie = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream((reponse + "\n").getBytes()));
            System.setOut(new PrintStream(sortie, true));
            new EnigmeMorse(null, new Scanner(System.in)).jouer();
        } finally {
            System.setIn(ancienneEntree);
            System.setOut(ancienneSortie);
        }
        return sortie.toString();
    }
     /**
     * Vérifie que la réponse {@code 7} est validée : le terminal affiche
     * le message de réussite « Bip vert ».
     */
    @Test
    void sept_est_la_bonne_reponse() {
        assertTrue(jouerAvec("7").contains("Bip vert"));
    }
    /**
     * Vérifie qu'aucun chiffre de 0 à 9, hormis {@code 7}, n'est accepté
     * par le terminal : le message « Bip vert » ne doit pas apparaître.
     */
    @Test
    void aucun_autre_chiffre_nest_la_bonne_reponse() {
        for (int chiffre = 0; chiffre <= 9; chiffre++) {
            if (chiffre != 7) {
                assertFalse(jouerAvec(String.valueOf(chiffre)).contains("Bip vert"),
                        "Le chiffre " + chiffre + " ne devrait pas être accepté");
            }
        }
    }
}
package src;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires JUnit de la classe {@link JustePrix}.
 *
 * Les saisies du joueur sont simulées avec un Scanner, et l'affichage
 * est capturé pour vérifier les messages.
 *
 * @author Ramy Djama
 * @version 1.0
 * @see JustePrix
 */
public class JustePrixTest {

    /**
     * Joue une partie avec des saisies simulées et capture l'affichage.
     *
     * @param saisies les lignes tapées par le joueur, séparées par des retours à la ligne
     * @param resultat tableau d'un élément qui reçoit le résultat de la partie
     * @return tout le texte affiché pendant la partie
     */
    private String jouerAvec(String saisies, boolean[] resultat) {
        Scanner scanner = new Scanner(saisies);
        JustePrix jeu = new JustePrix(new Chronometre(600), scanner);

        PrintStream sortieOriginale = System.out;
        ByteArrayOutputStream sortie = new ByteArrayOutputStream();
        System.setOut(new PrintStream(sortie));
        try {
            resultat[0] = jeu.justePrix(scanner);
        } finally {
            System.setOut(sortieOriginale);
        }
        return sortie.toString();
    }

    /**
     * Vérifie que le nom de l'énigme est correct.
     */
    @Test
    void testNomDeLEnigme() {
        JustePrix jeu = new JustePrix(new Chronometre(600), new Scanner(""));

        assertTrue(jeu.getNom().equals("Le Juste Prix"));
    }

    /**
     * Vérifie que le 67 fait gagner pendant la phase de devinette.
     */
    @Test
    void testCodeSecretFaitGagner() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("1000\n67\n", resultat);

        assertTrue(resultat[0]);
        assertTrue(texte.contains("La réponse secrète"));
    }

    /**
     * Vérifie que le 67 est refusé quand le joueur choisit son maximum.
     */
    @Test
    void testCodeSecretRefuseAuChoixDuMaximum() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("67\n1000\n67\n", resultat);

        assertTrue(texte.contains("Choix invalide. Entrez un nombre entre 1000 et 1000000."));
        assertTrue(resultat[0]);
    }

    /**
     * Vérifie qu'un maximum trop petit, trop grand ou non numérique est refusé.
     */
    @Test
    void testMaximumInvalideEstRefuse() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("999\n1000001\nabc\n1000\n67\n", resultat);

        assertTrue(texte.contains("Choix invalide. Entrez un nombre entre 1000 et 1000000."));
        assertTrue(texte.contains("Vincent Lagaffe prend un air mystérieux"));
        assertTrue(resultat[0]);
    }

    /**
     * Vérifie que Vincent annonce un prix entre 0 et le maximum choisi.
     */
    @Test
    void testVincentAnnonceLaFourchette() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("5000\n67\n", resultat);

        assertTrue(texte.contains("J'ai choisi un prix entre 0 et 5000."));
    }

    /**
     * Vérifie qu'une proposition hors de la fourchette est refusée.
     */
    @Test
    void testPropositionHorsFourchetteEstRefusee() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("1000\n5000\n-3\n67\n", resultat);

        assertTrue(texte.contains("Choix invalide. Entrez un prix entre 0 et 1000."));
        assertTrue(resultat[0]);
    }

    /**
     * Vérifie qu'une proposition invalide ne consomme aucun essai.
     */
    @Test
    void testPropositionInvalideNeConsommePasDEssai() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("1000\n5000\nabc\n67\n", resultat);

        assertTrue(!texte.contains("4 essai(s) restant(s)"));
    }

    /**
     * Vérifie qu'une proposition valide donne une indication à Vincent.
     */
    @Test
    void testPropositionValideDonneUneIndication() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("1000\n500\n67\n", resultat);

        assertTrue(texte.contains("C'est plus") || texte.contains("C'est moins")
                || texte.contains("C'est le juste prix"));
    }

    /**
     * Vérifie la défaite après cinq mauvaises propositions.
     * Le maximum est de 1 000 000 pour que le risque de trouver
     * le prix par hasard soit quasi nul.
     */
    @Test
    void testDefaiteApresCinqEssais() {
        boolean[] resultat = new boolean[1];
        String texte = jouerAvec("1000000\n1\n2\n3\n4\n5\n", resultat);

        assertTrue(!resultat[0]);
        assertTrue(texte.contains("GAME OVER"));
        assertTrue(texte.contains("Le juste prix était"));
    }
}
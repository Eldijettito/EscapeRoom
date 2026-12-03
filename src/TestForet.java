package src;

import java.util.Scanner;

/**
 * Classe de test du niveau Forêt de l'Escape Game.
 *
 * Permet de lancer directement le sixième niveau, sans passer par les
 * cinq niveaux précédents, afin de tester l'énigme finale.
 *
 * @author Ramy Djama
 * @version 1.0
 * @see Foret
 * @see Chronometre
 */
public class TestForet {

    /**
     * Point d'entrée du test.
     *
     * Crée un chronomètre de 600 secondes, le démarre, puis lance
     * le niveau de la forêt.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(600);
        chrono.demarrer();

        Scanner scanner = new Scanner(System.in);
        Foret foret = new Foret(chrono, scanner);

        foret.jouerNiveau();
    }
}
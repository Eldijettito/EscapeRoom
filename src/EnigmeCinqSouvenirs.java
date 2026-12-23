package src;

import java.util.Scanner;

/**
 * Représente l'énigme finale de la forêt : les quatre souvenirs.
 *
 * Le joueur doit saisir un code à quatre chiffres correspondant aux indices
 * découverts dans les quatre lieux précédents. Chaque mauvaise réponse entraîne
 * une pénalité de dix secondes et révèle progressivement un indice.
 *
 * @author Ramy Djama
 * @version 1.2
 * @see Enigme
 * @see Foret
 */
public class EnigmeCinqSouvenirs extends Enigme {

    /** Code final : cinéma (4), pièce glacée (2), chambre rose (4), cave (7). */
    private static final String CODE_FINAL = "4247";

    /** Pénalité en secondes pour chaque mauvaise réponse. */
    private static final int MALUS = 10;

    /** Indices progressifs proposés après chaque erreur. */
    private static final String[] INDICES = {
        "Indice 1 : Les chiffres suivent l'ordre de votre parcours : Cinéma, Pièce glacée, Chambre rose, Cave.",
        "Indice 2 : Cinéma = 1er chiffre du ticket. Pièce glacée = numéro du bon réactif.",
        "Indice 3 : Chambre rose = 1er chiffre de la boîte à musique. Cave = chiffre du terminal Morse."
    };

    /** Indique si l'énigme a été résolue. */
    private boolean resolue = false;

    /** Nombre de mauvaises réponses données par le joueur. */
    private int nbErreurs = 0;

    /**
     * Construit l'énigme des quatre souvenirs.
     *
     * @param chrono chronomètre partagé du jeu
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     */
    public EnigmeCinqSouvenirs(Chronometre chrono, Scanner scanner) {
        super("Les Quatre Souvenirs", chrono, scanner);
    }

    /**
     * Lance l'énigme : le joueur saisit le code jusqu'à le trouver
     * ou jusqu'à la fin du chronomètre.
     */
    @Override
    public void jouer() {

        pause(1000);
        System.out.println("Le portail est verrouillé par un cadenas à quatre chiffres.");
        System.out.println("Gravés sur le métal, quatre symboles vous rappellent votre parcours :");
        System.out.println("1. Le cinéma        : un indice de la dernière séance");
        System.out.println("2. La pièce glacée  : la réaction chimique");
        System.out.println("3. La chambre rose  : la boîte à musique");
        System.out.println("4. La cave          : un indice découvert pendant l'exploration");
        System.out.println("\nLe brouillard s'épaissit autour de vous...");

        while (!resolue && !chrono.estTermine()) {

            System.out.println("\nTemps restant : " + chrono.tempsRestant() + " secondes");
            System.out.print("Entrez le code à quatre chiffres : ");
            String reponse = scanner.nextLine().trim();

            if (!reponse.matches("\\d{4}")) {
                System.out.println("Le cadenas attend exactement quatre chiffres.");
            } else if (reponse.equals(CODE_FINAL)) {
                System.out.println("Le cadenas s'ouvre dans un déclic...");
                resolue = true;
            } else {
                nbErreurs++;
                System.out.println("Le cadenas reste fermé. Le brouillard se rapproche...");
                System.out.println("Mauvaise réponse ! Vous perdez " + MALUS + " secondes.");
                chrono.ajouterMalus(MALUS);
                donnerIndice();
            }
        }
    }

    /**
     * Affiche un indice en fonction du nombre d'erreurs.
     */
    private void donnerIndice() {
        if (nbErreurs <= INDICES.length) {
            System.out.println("\n" + INDICES[nbErreurs - 1]);
        } else {
            System.out.println("\nPlus d'indice disponible. Essayez encore !");
        }
    }

    /**
     * Met le programme en pause.
     *
     * @param millisecondes durée de la pause en millisecondes
     */
    private void pause(int millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Indique si l'énigme a été résolue.
     *
     * @return true si le bon code a été saisi
     */
    public boolean estResolue() {
        return resolue;
    }
}
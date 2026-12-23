package src;

import java.util.Scanner;

/**
 * Représente l'énigme finale de la forêt : les cinq souvenirs.
 *
 * Le joueur doit saisir un code à cinq chiffres correspondant aux indices
 * découverts dans les cinq lieux précédents. Chaque mauvaise réponse entraîne
 * une pénalité de dix secondes et révèle progressivement un indice.
 *
 * @author Ramy Djama
 * @version 3.0
 * @see Enigme
 * @see Foret
 */
public class EnigmeCinqSouvenirs extends Enigme {

    /** Code final à cinq chiffres permettant de déverrouiller le portail. */
    private static final String CODE_FINAL = "45247";

    /** Pénalité en secondes pour chaque mauvaise réponse. */
    private static final int MALUS = 10;

    /** Indices progressifs proposés après chaque erreur. */
    private static final String[] INDICES = {
        "Indice 1 : Le code contient cinq chiffres, un par lieu que vous avez traversé.",
        "Indice 2 : Les chiffres suivent l'ordre de votre parcours : Cinéma, Hôpital, Pièce glacée, Chambre rose, Cave.",
        "Indice 3 : Cinéma = 1er chiffre du ticket. Hôpital = Analyse sanguine. "
                + "Pièce glacée = numéro du bon réactif. "
                + "Chambre rose = 1er chiffre de la séquence de la boîte à musique."
    };

    /** Indique si l'énigme a été résolue. */
    private boolean resolue = false;

    /** Nombre de mauvaises réponses données par le joueur. */
    private int nbErreurs = 0;

    /**
     * Construit l'énigme des cinq souvenirs.
     *
     * @param chrono chronomètre partagé du jeu
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     */
    public EnigmeCinqSouvenirs(Chronometre chrono, Scanner scanner) {
        super("Les Cinq Souvenirs", chrono, scanner);
    }

    /**
     * Lance l'énigme : le joueur saisit le code jusqu'à le trouver
     * ou jusqu'à la fin du chronomètre.
     */
    @Override
    public void jouer() {

        pause(1000);
        System.out.println("Le portail est verrouillé par un cadenas à cinq chiffres.");
        System.out.println("Gravés sur le métal, cinq symboles vous rappellent votre parcours :");
        System.out.println("1. Le cinéma        : un indice de la dernière séance");
        System.out.println("2. L'hôpital        : une information du dossier médical");
        System.out.println("3. La pièce glacée  : la réaction chimique");
        System.out.println("4. La chambre rose  : la boîte à musique");
        System.out.println("5. La cave          : un indice découvert pendant l'exploration");
        System.out.println("\nLe brouillard s'épaissit autour de vous...");

        while (!resolue && !chrono.estTermine()) {

            System.out.println("\nTemps restant : " + chrono.tempsRestant() + " secondes");
            System.out.print("Entrez le code à cinq chiffres : ");
            String reponse = scanner.nextLine().trim();

            if (!reponse.matches("\\d{5}")) {
                System.out.println("Le cadenas attend exactement cinq chiffres.");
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
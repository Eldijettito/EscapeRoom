package src;

import java.util.Random;
import java.util.Scanner;

/**
 * Représente l'épilogue de l'Escape Game : le jeu du Juste Prix.
 *
 * Le joueur choisit d'abord un nombre maximum entre 1000 et 1 000 000.
 * Vincent Lagaffe tire ensuite un prix secret entre 0 et ce maximum.
 * Le joueur doit le trouver en un nombre limité d'essais.
 *
 * La réponse secrète 67 fait gagner immédiatement, mais seulement
 * pendant la phase où le joueur devine le prix.
 *
 * @author Ramy Djama
 * @version 2.0
 * @see Enigme
 */
public class JustePrix extends Enigme {

    /** Plus petit maximum que le joueur peut choisir. */
    private static final int MAXIMUM_MIN = 1000;

    /** Plus grand maximum que le joueur peut choisir. */
    private static final int MAXIMUM_MAX = 1000000;

    /** Nombre d'essais accordés au joueur. */
    private static final int NB_ESSAIS = 10;

    /** Réponse secrète qui fait gagner immédiatement. */
    private static final int CODE_SECRET = 67;

    /**
     * Construit le jeu du Juste Prix.
     *
     * @param chrono chronomètre partagé du jeu
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     */
    public JustePrix(Chronometre chrono, Scanner scanner) {
        super("Le Juste Prix", chrono, scanner);
    }

    /**
     * Affiche le titre puis lance le jeu.
     */
    @Override
    public void jouer() {
        afficherNom();
        justePrix(scanner);
    }

    /**
     * Déroule le jeu du Juste Prix.
     *
     * Le joueur choisit le maximum, Vincent tire un prix entre 0 et ce
     * maximum, puis le joueur cherche ce prix avec les indications
     * « C'est plus » et « C'est moins ».
     *
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     * @return true si le joueur gagne, false s'il perd
     */
    public boolean justePrix(Scanner scanner) {

        afficherHistoire();

        int maximum = choisirMaximum(scanner);
        int prixMystere = new Random().nextInt(maximum + 1);

        System.out.println("\nVincent Lagaffe prend un air mystérieux...");
        System.out.println("\"J'ai choisi un prix entre 0 et " + maximum + ".\"");
        System.out.println("\"Trouvez-le en " + NB_ESSAIS + " essais, ou je vous plante !\"");

        int essaisRestants = NB_ESSAIS;

        while (essaisRestants > 0) {

            System.out.print("\nVotre prix (" + essaisRestants + " essai(s) restant(s)) : ");
            int proposition = lireNombre(scanner);

            if (proposition == CODE_SECRET) {
                Affichage.reussite("67 !!! La réponse secrète !\n"
                        + "Vous avez tout gagné, vous êtes trop fort !\n"
                        + "Vincent Lagaffe vous laisse sortir avec toute la liasse.");
                return true;
            }

            if (proposition < 0 || proposition > maximum) {
                System.out.println("Choix invalide. Entrez un prix entre 0 et " + maximum + ".");
                continue;
            }

            essaisRestants--;

            if (proposition == prixMystere) {
                Affichage.reussite("Vincent Lagaffe : \"C'est le juste prix !\"\n"
                        + "Il baisse son couteau en grimaçant et s'efface dans l'obscurité.");
                return true;
            } else if (proposition < prixMystere) {
                Affichage.echec("Vincent Lagaffe : \"C'est plus !\"");
            } else {
                Affichage.echec("Vincent Lagaffe : \"C'est moins !\"");
            }
        }

        afficherDefaite(prixMystere);
        return false;
    }

    /**
     * Demande au joueur le prix maximum du jeu.
     *
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     * @return un nombre compris entre MAXIMUM_MIN et MAXIMUM_MAX
     */
    private int choisirMaximum(Scanner scanner) {
        while (true) {
            System.out.print("\nChoisissez un nombre entre " + MAXIMUM_MIN
                    + " et " + MAXIMUM_MAX + " : ");
            int choix = lireNombre(scanner);

            if (choix >= MAXIMUM_MIN && choix <= MAXIMUM_MAX) {
                return choix;
            }
            System.out.println("Choix invalide. Entrez un nombre entre "
                    + MAXIMUM_MIN + " et " + MAXIMUM_MAX + ".");
        }
    }

    /**
     * Lit un nombre entier saisi par le joueur.
     *
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     * @return le nombre saisi, ou -1 si la saisie n'est pas un nombre
     */
    private int lireNombre(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Affiche l'introduction du jeu.
     */
    private void afficherHistoire() {
        System.out.println("Vous êtes enfin libre, vous décidez de profiter de la vie !");
        System.out.println("Bip Biiiiip...");
        System.out.println("Une voiture apparaît sur votre droite.");
        System.out.println("\"Oui bonjour, c'est Vincent Lagaffe !\"");

        Affichage.separation();

        System.out.println("Il vous demande de monter dans sa voiture.");
        System.out.println("Vous montez et fermez la portière.");
        System.out.println("Click...");
        System.out.println("La porte est verrouillée... vous êtes coincé avec Vincent Lagaffe.");

        Affichage.separation();

        System.out.println("Il sort une liasse de billets et vous propose un jeu.");
    }

    /**
     * Affiche la fin de partie lorsque tous les essais sont utilisés.
     *
     * @param prixMystere le prix qu'il fallait trouver
     */
    private void afficherDefaite(int prixMystere) {
        System.out.println();
        System.out.println("====================================");
        System.out.println("GAME OVER !");
        System.out.println("====================================");
        System.out.println();
        System.out.println("Vincent Lagaffe : \"Perdu ! Le juste prix était " + prixMystere + ".\"");
        System.out.println("Il s'avance vers vous, un couteau à la main...");
        System.out.println("Vous vous faites planter par Vincent Lagaffe.");
        System.out.println();
        System.out.println("====================================");
    }
}
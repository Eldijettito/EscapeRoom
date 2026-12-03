package src;

import java.util.Scanner;

/**
 * Première énigme de la pièce glacée : la réaction exothermique.
 * Le joueur doit choisir le réactif qui libère de la chaleur.
 *
 * @author Raphael Guinet
 */
public class EnigmeReactionExothermique extends Enigme {

    private final Scanner scanner;
    private final PieceGlacee piece;

    /**
     * Construit l'énigme de la réaction exothermique.
     *
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     * @param piece la pièce glacée
     */
    public EnigmeReactionExothermique(Chronometre chrono, Scanner scanner, PieceGlacee piece) {
        super("La reaction exothermique", chrono, scanner);
        this.scanner = scanner;
        this.piece = piece;
    }

    /**
     * Lance l'énigme jusqu'à ce que le joueur trouve le bon réactif
     * ou que le temps soit écoulé.
     */
    @Override
    public void jouer() {

        System.out.println("Une boite metallique est emprisonnee dans la glace.");
        System.out.println("Pres de vous, trois reactifs chimiques sont poses sur une table.");
        System.out.println("Un dispositif ferme permet de dissoudre un reactif dans de l'eau.");
        System.out.println("Il faut choisir celui dont la dissolution libere de la chaleur");
        System.out.println("pour faire fondre la glace.");

        boolean resolue = false;

        while (!resolue && !chrono.estTermine()) {

            System.out.println("\nQuel reactif choisissez-vous ?");
            System.out.println("1. Phenol-chloroforme");
            System.out.println("2. Chlorure de calcium anhydre (CaCl2)");
            System.out.println("3. EDTA");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine();

            if (choix.equals("1")) {
                Affichage.echec("Ce n'est pas le bon reactif.");
                expliquerPhenolChloroforme();
                piece.penaliser(10);

            } else if (choix.equals("2")) {
                Affichage.reussite("La glace fond lentement autour de la boite metallique.");
                expliquerCaCl2();
                resolue = true;

            } else if (choix.equals("3")) {
                Affichage.echec("Ce n'est pas le bon reactif.");
                expliquerEDTA();
                piece.penaliser(10);

            } else {
                System.out.println("Choix invalide. Tapez 1, 2 ou 3.");
            }
        }
    }

    private void expliquerPhenolChloroforme() {
        System.out.println("Explication : le phenol-chloroforme sert a extraire et separer");
        System.out.println("les acides nucleiques (ADN et ARN) des proteines.");
        System.out.println("Il ne libere pas de chaleur de facon utile ici.");
    }

    private void expliquerCaCl2() {
        System.out.println("Explication : la dissolution du chlorure de calcium anhydre");
        System.out.println("dans l'eau est exothermique : elle libere de la chaleur.");
    }

    private void expliquerEDTA() {
        System.out.println("Explication : l'EDTA est un agent chelateur.");
        System.out.println("Il fixe les ions metalliques, mais il ne degage pas de chaleur.");
    }
}

package src;
import java.util.Scanner;

/**
 * Troisième énigme de la pièce glacée : la porte gelée.
 * Le joueur doit utiliser la barre métallique pour briser la glace.
 *
 * @author Raphael Guinet
 */
public class EnigmePorteGelee extends Enigme {

    private final Scanner scanner;
    private final PieceGlacee piece;

    /**
     * Construit l'énigme de la porte gelée.
     *
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     * @param piece la pièce glacée
     */
    public EnigmePorteGelee(Chronometre chrono, Scanner scanner, PieceGlacee piece) {
        super("La porte gelee", chrono, scanner);
        this.scanner = scanner;
        this.piece = piece;
    }

    /**
     * Lance l'énigme jusqu'à ce que le joueur ouvre la porte
     * ou que le temps soit écoulé.
     */
    @Override
    public void jouer() {

        System.out.println("La porte est completement prise dans la glace.");

        boolean resolue = false;

        while (!resolue && !chrono.estTermine()) {

            System.out.println("\nQue faites-vous ?");
            System.out.println("1. Attendre que la glace fonde");
            System.out.println("2. Utiliser la barre metallique pour briser la glace");
            System.out.println("3. Forcer la porte a mains nues");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine();

            if (choix.equals("1")) {
                Affichage.echec("Vous attendez... mais la glace fond tres lentement.");
                piece.penaliser(10);

            } else if (choix.equals("2")) {

                if (piece.possedeBarreMetallique()) {
                    piece.setBarreMetallique(false);

                    Affichage.reussite("La glace se brise en mille morceaux !\n"
                            + "(La barre metallique est consommee.)\n"
                            + "La porte s'ouvre.");

                    resolue = true;

                } else {
                    System.out.println("Vous n'avez plus de barre metallique.");
                }

            } else if (choix.equals("3")) {
                Affichage.echec("Vos mains collent a la glace. Ca fait tres mal !");
                piece.penaliser(10);

            } else {
                System.out.println("Choix invalide. Tapez 1, 2 ou 3.");
            }
        }
    }
}
package src;

import java.util.Scanner;

/**
 * Deuxième énigme de la pièce glacée : le corps congelé.
 * Le joueur doit examiner le corps, trouver un casier et récupérer
 * la barre métallique nécessaire pour ouvrir la porte.
 *
 * @author Raphael Guinet
 */
public class EnigmeCorpsCongele extends Enigme {

    private final Scanner scanner;
    private final PieceGlacee piece;

    /**
     * Construit l'énigme du corps congelé.
     *
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     * @param piece la pièce glacée
     */
    public EnigmeCorpsCongele(Chronometre chrono, Scanner scanner, PieceGlacee piece) {
        super("Le corps congele", chrono, scanner);
        this.scanner = scanner;
        this.piece = piece;
    }

    /**
     * Lance l'énigme et permet au joueur de récupérer la barre métallique.
     * Le chronomètre est vérifié à chaque étape.
     */
    @Override
    public void jouer() {

        System.out.println("La glace a fondu. Vous recuperez la petite boite metallique.");
        System.out.println("Elle contient une cle et une note.");

        boolean cle = true;

        System.out.println("(Objet obtenu : une cle)");
        System.out.println("\nLa note dit :");
        System.out.println("\"Celui qui detient la sortie ne peut plus ouvrir les yeux.\"");

        // Etape 1 : chercher le corps congelé
        boolean zoneTrouvee = false;

        while (!zoneTrouvee && !chrono.estTermine()) {

            System.out.println("\nOu cherchez-vous ?");
            System.out.println("1. Le mur de glace");
            System.out.println("2. Le corps congele");
            System.out.println("3. Le sol de la chambre");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine();

            if (choix.equals("2")) {
                zoneTrouvee = true;

            } else if (choix.equals("1") || choix.equals("3")) {
                Affichage.echec("Vous ne trouvez rien d'interessant ici.");
                piece.penaliser(10);

            } else {
                System.out.println("Choix invalide. Tapez 1, 2 ou 3.");
            }
        }

        // Vérification du temps après la première étape
        if (chrono.estTermine()) {
            return;
        }

        // Etape 2 : utiliser la lampe torche
        System.out.println("\nLe corps est dans l'ombre.");
        System.out.println("Batterie disponible : " + piece.getBatterie() + "%");
        System.out.print("Appuyez sur entree pour fouiller avec la lampe.");

        scanner.nextLine();

        if (chrono.estTermine()) {
            return;
        }

        piece.consommerBatterie(10);

        System.out.println("\nVous fouillez la zone sombre avec votre lampe.");
        System.out.println("Derriere le corps gele, vous reperez un casier verrouille.");
        System.out.println("Batterie restante : " + piece.getBatterie() + "%");

        // Etape 3 : ouvrir le casier avec la clé
        System.out.print("\nAppuyez sur entree pour utiliser la cle sur le casier.");

        scanner.nextLine();

        if (chrono.estTermine()) {
            return;
        }

        if (cle) {
            cle = false;
            System.out.println("\nLa cle tourne dans la serrure. Le casier s'ouvre !");
            System.out.println("(La cle disparait de votre inventaire.)");
        }

        System.out.println("\nA l'interieur, vous trouvez :");
        System.out.println("- une commande pour arreter le systeme de refroidissement");
        System.out.println("- une barre metallique");

        piece.setBarreMetallique(true);

        System.out.println("(Objet obtenu : une barre metallique)");

        // Etape 4 : actionner la commande
        System.out.print("\nAppuyez sur entree pour actionner la commande.");

        scanner.nextLine();

        if (chrono.estTermine()) {
            return;
        }

        Affichage.reussite("Le systeme de refroidissement est coupe.\n"
                + "Mais la porte reste bloquee par la glace...");
    }
}
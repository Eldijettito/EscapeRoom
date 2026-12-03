package src;
import java.util.Scanner;

/**
 * Représente la deuxième énigme du cinéma.
 * Le joueur doit trouver le bon ordre des interrupteurs grâce à une inscription.
 *
 * @author Fany Bouffard
 */
public class EnigmeProjecteur extends Enigme {

    /** Niveau de batterie de la lampe torche en pourcentage. */
    private int batterie = 100;

    /**
     * Construit l'énigme du projecteur avec son titre et le chronomètre du jeu.
     *
     * @param chrono le chronomètre partagé utilisé pour gérer le temps et les malus
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     */
    public EnigmeProjecteur(Chronometre chrono, Scanner scanner) {
        super("Le projecteur", chrono, scanner);
    }

    /**
     * Lance l'énigme : éclaire l'inscription murale avec la lampe torche puis boucle jusqu'à la
     * bonne combinaison d'interrupteurs ({@code "312"}) ou l'expiration du chronomètre.
     */
    @Override
    public void jouer() {

        boolean resolu = false;

        System.out.println("Vous entrez dans une cabine sombre.");
        System.out.println("Vous trouvez trois interrupteurs : 1, 2 et 3.");
        System.out.println();
        System.out.println("Votre lampe torche permet d'éclairer le mur.");
        System.out.println("Batterie disponible : " + batterie + "%");

        System.out.print("Appuyez sur entrée pour utiliser la lampe.");
        scanner.nextLine();

        batterie = batterie - 10;

        System.out.println("\nVous éclairez le mur.");
        System.out.println("Une inscription apparaît :");
        System.out.println("\"Le dernier ouvre la marche,");
        System.out.println("le premier vient ensuite,");
        System.out.println("et celui du milieu termine.\"");

        System.out.println("Batterie restante : " + batterie + "%");

        while (!resolu && !chrono.estTermine()) {

            System.out.print("\nEntrez l'ordre des interrupteurs : ");
            String reponse = scanner.nextLine();

            if (reponse.equals("312")) {

                Affichage.reussite("Le projecteur s'allume !");
                System.out.println("Vous avez résolu la deuxième énigme.");
                resolu = true;

            } else {

                Affichage.echec("Le projecteur émet un bruit inquiétant...");
                chrono.ajouterMalus(10);

                System.out.println("Vous perdez 10 secondes.");
                System.out.println("Temps restant : " + chrono.tempsRestant() + " secondes.");
                Affichage.separation();
            }
        }
    }
}
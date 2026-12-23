package src;

import java.util.Scanner;

/**
 * Représente l'énigme du code de sortie,
 * troisième énigme du niveau Hôpital.
 * Le joueur doit assembler les chiffres obtenus
 * dans les deux énigmes précédentes.
 *
 * @author Coline
 */
public class EnigmeCodeHopital extends Enigme {

    /**
     * Construit l'énigme du code de sortie.
     * @param chrono le chronomètre du jeu
     */
    public EnigmeCodeHopital(Chronometre chrono,  Scanner scanner) {
        super("Le code de la porte", chrono, scanner);
    }

    /**
     * Lance le déroulement de l'énigme.
     * Le joueur doit saisir le code final pour
     * déverrouiller la porte de l'hôpital.
     *
     * @see src.Enigme#jouer()
     */
    @Override
    public void jouer() {

        Scanner scanner = new Scanner(System.in);
        String code = "";

        System.out.println("\nVous vous dirigez vers la porte de sortie.");
        System.out.println("Un clavier numérique est fixé au mur.");

        Affichage.separation();

        System.out.println("Vous avez découvert les chiffres suivants :");
        System.out.println("- Les deux premiers chiffres : 34");
        System.out.println("- Le dernier chiffre : 5");

        System.out.println("\nAssemblez les chiffres pour trouver le code.");

        Affichage.separation();

        while (!code.equals("345") && !chrono.estTermine()) {

            System.out.print("Entrez le code : ");
            code = scanner.next();

            if (chrono.estTermine()) {
                return;
            }

            if (code.equals("345")) {

                Affichage.reussite(
                    "Le clavier émet un bip sonore..."
                );

                System.out.println("Le code est correct !");
                System.out.println("La porte vient de se déverrouiller.");

            } else {

                Affichage.echec(
                    "Le clavier affiche CODE INCORRECT..."
                );

                chrono.ajouterMalus(10);

                System.out.println("Pénalité : -10 secondes");
                System.out.println(
                    "Temps restant : " + chrono.tempsRestant() + " secondes"
                );

                Affichage.separation();
            }
        }
    }
}

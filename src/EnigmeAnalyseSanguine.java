package src;

import java.util.Scanner;

/**
 * Représente l'énigme des analyses sanguines,
 * deuxième énigme du niveau Hôpital.
 * Le joueur doit interpréter les résultats biologiques
 * pour trouver le troisième chiffre du code.
 *
 * @author Coline
 */
public class EnigmeAnalyseSanguine extends Enigme {

    /**
     * Construit l'énigme des analyses sanguines.
     * @param chrono le chronomètre du jeu
     */
    public EnigmeAnalyseSanguine(Chronometre chrono,  Scanner scanner) {
        super("Les analyses sanguines", chrono, scanner);
    }

    /**
     * Lance le déroulement de l'énigme.
     * Le joueur doit repérer le résultat des globules blancs
     * et effectuer le calcul demandé.
     *
     * @see src.Enigme#jouer()
     */
    @Override
    public void jouer() {

        Scanner scanner = new Scanner(System.in);
        String reponse = "";

        System.out.println("\nL'ordinateur affiche un bilan biologique.");

        Affichage.separation();

        System.out.println("BILAN SANGUIN");
        System.out.println("Globules rouges : 4,8 T/L");
        System.out.println("Globules blancs : 7,2 G/L");
        System.out.println("Plaquettes : 250 G/L");
        System.out.println("Hémoglobine : 14 g/dL");

        Affichage.separation();

        System.out.println("Un message apparaît sur l'écran :");
        System.out.println("\"Pour compléter le code, additionnez");
        System.out.println("les deux premiers chiffres du résultat");
        System.out.println("des globules blancs, puis soustrayez");
        System.out.println("le nombre de lettres du mot SANG.\"");

        System.out.println("\nQuel est le résultat du calcul ?");

        while (!reponse.equals("5") && !chrono.estTermine()) {

            System.out.print("Votre réponse : ");
            reponse = scanner.next();

            if (chrono.estTermine()) {
                return;
            }

            if (reponse.equals("5")) {

                Affichage.reussite(
                    "L'ordinateur affiche une suite de chiffres..."
                );

                System.out.println("Vous avez trouvé le dernier chiffre !");

            } else {

                Affichage.echec(
                    "L'écran clignote et affiche une erreur..."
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
